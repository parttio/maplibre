package org.vaadin.addons.maplibre;

import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.ClientCallable;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.HasSize;
import com.vaadin.flow.component.HasStyle;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.page.PendingJavaScriptResult;
import com.vaadin.flow.di.Instantiator;
import com.vaadin.flow.dom.DomEvent;
import com.vaadin.flow.server.VaadinContext;
import com.vaadin.flow.server.VaadinService;
import org.apache.velocity.VelocityContext;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.PrecisionModel;
import org.locationtech.jts.io.geojson.GeoJsonWriter;
import com.vaadin.flow.function.SerializableConsumer;
import tools.jackson.databind.json.JsonMapper;
import java.util.LinkedHashMap;
import org.vaadin.addons.maplibre.dto.AbstractKebabCasedDto;
import org.vaadin.addons.maplibre.dto.ColorModule;
import org.vaadin.addons.maplibre.dto.AbstractMapSource;
import org.vaadin.addons.maplibre.dto.AnimationOptions;
import org.vaadin.addons.maplibre.dto.FitBoundsOptions;
import org.vaadin.addons.maplibre.dto.LayerDefinition;
import org.vaadin.addons.maplibre.dto.LayoutProperties;
import org.vaadin.addons.maplibre.dto.PaintProperties;
import org.vaadin.addons.maplibre.dto.LineLayerDefinition;
import org.vaadin.addons.maplibre.dto.Projection;
import org.vaadin.addons.maplibre.dto.RasterLayerDefinition;
import org.vaadin.addons.maplibre.dto.RasterMapSource;
import org.vaadin.addons.velocitycomponent.AbstractVelocityJsComponent;
import tools.jackson.databind.JsonNode;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * A Java/Vaadin API for MapLibre GL JS.
 */
@Tag("div")
public class MapLibre extends AbstractVelocityJsComponent implements HasSize, HasStyle {

    /**
     * The MapLibre GL JS version loaded by default from unpkg.com.
     */
    public static final String MAPLIBRE_VERSION = "6.23.0";

    /**
     * The PMTiles JS library version, loaded lazily from unpkg.com the first time
     * a source with a {@code pmtiles://} URL is used.
     */
    public static final String PMTILES_VERSION = "4.5.0";

    static GeometryFactory gf = new GeometryFactory(new PrecisionModel(PrecisionModel.FLOATING), 4326);

    private final HashMap<String, Layer> idToLayer = new HashMap<>();
    // base style as Json
    private String styleJson;
    // base style url
    private String styleUrl;
    private ArrayList<MoveEndListener> moveEndListeners;
    private Coordinate center;
    private Double zoomLevel;
    private HashMap<String, Runnable> jsCallbacks = new HashMap<>();
    private List<MapClickListener> mapClickListeners;
    private boolean initialized;
    private boolean detached;
    private LinkedList<Runnable> deferredJsCalls = new LinkedList<>();
    private Polygon lastKnownViewPort;
    private boolean interactive = true;
    private boolean cooperativeGestures;
    private final List<String> customAttributions = new ArrayList<>();

    public MapLibre() {

        BaseMapConfigurer provider = null;
        try {
            Instantiator instantiator = VaadinService.getCurrent().getInstantiator();
            provider = instantiator.getOrCreate(BaseMapConfigurer.class);
        } catch (Exception e) {
            Logger.getLogger(getClass().getName()).log(Level.FINE, "Error finding base map provider", e);
        }
        if(provider == null) {
            // No bean to configure found, check context (original hack)
            VaadinContext context = VaadinService.getCurrent().getContext();
            provider = context.getAttribute(BaseMapConfigurer.class);
        }
        if(provider == null) {
            // this is probably useful only for demos
            provider = map -> map.styleUrl  = "https://demotiles.maplibre.org/style.json";
        }
        provider.configure(this);
    }

    public MapLibre(URI styleUrl) {
        this.styleUrl = styleUrl.toString();
    }

    public MapLibre(String styleUrl) {
        this.styleUrl = styleUrl;
    }

    public MapLibre(InputStream styleJson) {
        try {
            this.styleJson = new String(styleJson.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * In case the empty constructor is used, this initialisation method (or one of its
     * overloaded variantes) needs to be called before the component is added to the UI.
     * Most likely you'll call this from your BaseMapConfigurer.
     *
     * @param styleJsonOrURI the style as raw JSON or as string uri
     */
    public void initStyle(String styleJsonOrURI) {
        if(styleJsonOrURI.startsWith("{")) {
            this.styleJson = styleJsonOrURI;
        } else {
            try {
                styleUrl = new URI(styleJsonOrURI).toString();
            } catch (URISyntaxException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * In case the empty constructor is used, this initialisation method (or one of its
     * overloaded variantes) needs to be called before the component is added to the UI.
     * Most likely you'll call this from your BaseMapConfigurer.
     *
     * @param styleUri the URI from which the style will be loaded
     */
    public void initStyle(URI styleUri) {
        this.styleUrl = styleUri.toString();
    }

    /**
     * In case the empty constructor is used, this initialisation method (or one of its
     * overloaded variantes) needs to be called before the component is added to the UI.
     * Most likely you'll call this from your BaseMapConfigurer.
     *
     * @param styleJson the input stream from where the style JSON is loaded from
     */
    public void initStyle(InputStream styleJson) {
        try {
            this.styleJson = new String(styleJson.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Adds a custom attribution shown in the map's attribution control, alongside
     * the base map and source attributions (in the same listing, not a separate
     * control). This is the proper way to credit data whose source type cannot
     * carry an attribution itself, such as an
     * {@link org.vaadin.addons.maplibre.dto.ImageMapSource image} overlay.
     * <p>
     * Must be called before the map is attached/initialized (e.g. in the
     * constructor of your view); MapLibre only accepts custom attribution when the
     * attribution control is created.
     *
     * @param attribution the attribution text (may contain HTML, e.g. a link)
     */
    public void addCustomAttribution(String attribution) {
        if (initialized) {
            throw new IllegalStateException(
                    "Custom attribution must be added before the map is initialized/attached.");
        }
        customAttributions.add(attribution);
    }

    private void init() {
        if (!initialized) {
            if(getWidth() == null && getMinWidth() == null) {
                setWidth("100%");
                setMinWidth("100px");
            }
            if(getHeight() == null && getMinHeight() == null) {
                setHeight("100%");
                setMinHeight("100px");
            }
            loadMapLibreJs();
            jsTemplate("org/vaadin/addons/maplibre/mapinit.js", Map.of(
                    "style", styleJson == null ? "null" : styleJson, // Map.of is not nullsafe :-(
                    "styleUrl", styleUrl == null ? "null" : toJsString(styleUrl),
                    "setCenter", center != null,
                    "setZoom", zoomLevel != null,
                    "interactive", interactive,
                    "cooperativeGestures", cooperativeGestures,
                    "customAttribution", customAttributions.isEmpty() ? "null"
                            : AbstractKebabCasedDto.mapper.writeValueAsString(customAttributions)
            ));
            initialized = true;
        }
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        init();
        if (detached) {
            Logger.getLogger(getClass().getName()).log(Level.WARNING, "Re-attaching old map not currently supported. If this is not a re-sync request by Flow, the map might be non-functional.");
        }
        super.onAttach(attachEvent);
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        super.onDetach(detachEvent);
        detached = true;
    }

    /**
     * Loads the MapLibre JS library to the host page.
     * Not using @JavaScript annotation, as not all users
     * necessarily want to use the unpkg.com CDN.
     *
     * <p>Override if you want for example
     * to load it from a local file instead of from unpkg.com.</p>
     */
    protected void loadMapLibreJs() {
        UI current = UI.getCurrent();
        if(current != null) {
            String dist = "https://unpkg.com/maplibre-gl@" + MAPLIBRE_VERSION + "/dist/";
            current.getPage().addStyleSheet(dist + "maplibre-gl.css");
            // MapLibre 6+ is ESM-only (no UMD bundle defining the maplibregl global).
            // Expose the module as the maplibregl global, as the rest of the add-on
            // expects. Eager module dependencies are loaded before the following
            // JS invocations (e.g. mapinit.js) are executed.
            // The pmtiles:// protocol (single-file PMTiles archives read with HTTP range
            // requests) loads the PMTiles library only when the first such tile is requested,
            // so maps without PMTiles sources do not pay for it. Kept on one line without
            // '#' or '%' characters, as the module is passed as a plain data URL.
            String pmtiles = "https://unpkg.com/pmtiles@" + PMTILES_VERSION + "/dist/pmtiles.js";
            current.getPage().addJsModule("data:text/javascript,import * as m from '"
                    + dist + "maplibre-gl.mjs'; window.maplibregl = m;"
                    + " let p; const load = () => p ??= new Promise((ok, fail) => {"
                    + " const s = document.createElement('script'); s.src = '" + pmtiles + "';"
                    + " s.onload = () => ok(new window.pmtiles.Protocol()); s.onerror = fail;"
                    + " document.head.appendChild(s); });"
                    + " m.addProtocol('pmtiles', async (params, abort) => (await load()).tile(params, abort));");
        }
    }

    public Double getZoomLevel() {
        return zoomLevel;
    }

    public void setZoomLevel(double zoomLevel) {
        this.zoomLevel = zoomLevel;
        if(initialized) {
            js("map.setZoom($this.zoomLevel);");
        }
    }

    /**
     * Returns the defined center of this map.
     * Note that user can most likely pan the map.
     * Use getViewPort() method to detect the current value
     * from the client side.
     *
     * @return the last set center of this map.
     * @deprecated Might contain outdated value, consider using getViewPort()
     */
    @Deprecated
    public Coordinate getCenter() {
        return center;
    }

    public void setCenter(Coordinate coordinate) {
        this.center = coordinate;
        if (initialized) {
            js("map.setCenter($GeoJsonHelper.toJs($this.center));");
        }
    }

    public void setCenter(Geometry geom) {
        setCenter(geom.getCentroid().getCoordinate());
    }

    public void setBearing(double bearing) {
        js("map.setBearing($bearing);", Map.of("bearing", bearing));
    }

    private void addSource(String name, Geometry geometry) {
        js("""
                    map.addSource('$name', {
                      'type': 'geojson',
                      'data': $GeoJsonHelper.toJs($geometry)
                    });
                """, Map.of("name", name, "geometry", geometry));
    }

    /**
     * Adds a new layer only on the client side
     *
     * @param name        the name of the new layer
     * @param source      the source id
     * @param sourceLayer the source layer
     * @param linePaint   the paint for the features
     * @return Layer handle (e.g. to remove the layer)
     */
    public SourceLayer addLineLayer(String name, String source, String sourceLayer, LinePaint linePaint) {
        if(name == null) {
            name = UUID.randomUUID().toString();
        }
        LineLayerDefinition lineLayerDefinition = new LineLayerDefinition(name);
        lineLayerDefinition.setSourceLayer(sourceLayer);
        lineLayerDefinition.setSource(source);
        lineLayerDefinition.setPaint(linePaint);
        js("""
            map.addLayer($lineLayer);
        """, Map.of("lineLayer", lineLayerDefinition));
        return new SourceLayer(name, this);
    }

    /**
     * Adds a new layer only on the client side
     *
     * @param layerDefinition the layer definition
     * @return Layer handle (e.g. to remove the layer)
     */
    public SourceLayer addSourceLayer(LayerDefinition layerDefinition) {
        return addSourceLayer(layerDefinition, null);
    }

    /**
     * Adds a new layer only on the client side, below an existing layer. Handy for inserting
     * layers into a style loaded from a URL, e.g. under the labels of the base map.
     *
     * @param layerDefinition the layer definition
     * @param beforeLayerId   the id of the existing layer that the new layer is placed below;
     *                        if {@code null}, the layer is added on top of all layers
     * @return Layer handle (e.g. to remove the layer)
     */
    public SourceLayer addSourceLayer(LayerDefinition layerDefinition, String beforeLayerId) {
        if(layerDefinition.getId() == null) {
            layerDefinition.setId(UUID.randomUUID().toString());
        }
        js("""
            map.addLayer($layerDefinition, $beforeId);
        """, Map.of("layerDefinition", layerDefinition, "beforeId", toJson(beforeLayerId)));
        return new SourceLayer(layerDefinition.getId(), this);
    }

    /**
     * Adds a raster tile layer (XYZ/TMS/WMTS background map) on top of the current
     * map. This is a convenience for the common case of showing tiled raster
     * imagery, such as satellite/orthophoto layers or scanned map tiles.
     * <p>
     * The tiles are assumed to be 256&times;256 pixels. For full control over the
     * source (tile size, scheme, attribution, zoom range, opacity, ...), build a
     * {@link RasterMapSource} yourself and use the
     * {@link #addRasterTileLayer(String, RasterMapSource)} overload, or the lower
     * level {@link #addSource(String, AbstractMapSource)} +
     * {@link #addSourceLayer(LayerDefinition)} with a {@link RasterLayerDefinition}.
     *
     * @param id               the id used for both the source and the layer
     * @param tileUrlTemplates one or more tile URL templates, e.g.
     *                         {@code "https://example.com/tiles/{z}/{x}/{y}.jpg"}
     * @return Layer handle (e.g. to remove the layer)
     */
    public SourceLayer addRasterTileLayer(String id, String... tileUrlTemplates) {
        RasterMapSource source = RasterMapSource.ofTiles(tileUrlTemplates);
        source.setTileSize(256);
        return addRasterTileLayer(id, source);
    }

    /**
     * Adds a raster tile layer for the given pre-configured source on top of the
     * current map.
     *
     * @param id     the id used for both the source and the layer
     * @param source the raster source to render
     * @return Layer handle (e.g. to remove the layer)
     */
    public SourceLayer addRasterTileLayer(String id, RasterMapSource source) {
        addSource(id, source);
        return addSourceLayer(new RasterLayerDefinition(id, id));
    }

    /**
     * Adds a new layer only on the client side
     *
     * @param source      the source id
     * @param sourceLayer the source layer
     * @param linePaint   the paint for the features
     * @return Layer handle (e.g. to remove the layer)
     */
    public SourceLayer addLineLayer(String source, String sourceLayer, LinePaint linePaint) {
        return this.addLineLayer(null, source, sourceLayer, linePaint);
    }

    public LineLayer addLineLayer(LineString geometry, LinePaint linePaint) {
        String id = UUID.randomUUID().toString();
        addSource(id, geometry);
        return addLineLayer(id, id, null, linePaint, geometry);
    }

    public Layer addFillLayer(Polygon polygon, FillPaint style) {
        String id = UUID.randomUUID().toString();
        addSource(id, polygon);
        return addFillLayer(id, id, null, style, polygon);
    }

    public Layer addFillLayer(Geometry geom, FillPaint style) {
        String id = UUID.randomUUID().toString();
        addSource(id, geom);
        return addFillLayer(id, id, null, style, geom);
    }

    protected Layer addFillLayer(String name, String source, String sourceLayer, FillPaint paintJson, Geometry geom) {
        if (sourceLayer == null) {
            sourceLayer = "";
        } else {
            sourceLayer = "'source-layer': '%s',".formatted(sourceLayer);
        }
        js("""
                    map.addLayer({
                      'id': '%s',
                      'type': 'fill',
                      'source': '%s',
                      %s
                      'layout': {},
                      'paint': %s
                    });
                """.formatted(name, source, sourceLayer, paintJson), Collections.emptyMap());
        return new GeometryLayer(this, name, geom);
    }

    protected LineLayer addLineLayer(String name, String source, String sourceLayer, LinePaint paint, Geometry geom) {
        LineLayerDefinition lineLayer = new LineLayerDefinition(name);
        lineLayer.setSourceLayer(sourceLayer);
        lineLayer.setSource(source);
        lineLayer.setPaint(paint);

        js("""
            map.addLayer($lineLayer);
        """, Map.of("lineLayer", lineLayer));
        return new LineLayer(this, name, geom);
    }

    protected void addLayer(String rawStyleJson) {
        js("""
            map.addLayer($styleJson);
            """, Map.of("styleJson", rawStyleJson));
    }

    public void removeLayer(Layer layer) {
        if (layer instanceof Marker m) {
            js("""
                        component.markers['$id'].remove();
                    """, Map.of("id", m.id));
        } else {
            js("""
                        const layerId = $id;
                        if (map.getLayer(layerId)) {
                            map.removeLayer(layerId);
                        }
                        if (map.getSource(layerId) && !map.getStyle().layers.some(l => l.source === layerId)) {
                            map.removeSource(layerId);
                        }
                    """, Map.of("id", toJson(layer.id)));
        }
        idToLayer.remove(layer.id);
    }

    public void addSource(String name, String sourceDeclarationJson) {
        js("""
                    map.addSource('$name', $sourceDeclarationJson);
                """, Map.of("name", name, "sourceDeclarationJson", sourceDeclarationJson));
    }

    public void addSource(String name, AbstractMapSource source) {
        js("""
                    map.addSource('$name', $sourceDeclarationJson);
                """, Map.of("name", name, "sourceDeclarationJson", source));
    }

    public void addSprite(String name, String spriteUrl) {
        js("""
            map.addSprite($name, $spriteUrl);
        """, Map.of("name", toJsString(name), "spriteUrl", toJsString(spriteUrl)));
    }

    public void setProjection(Projection projection) {
        js("""
            map.setProjection($projection);
        """, Map.of("projection", projection));
    }

    public Marker addMarker(Point point) {
        return addMarker(point.getX(), point.getY());
    }

    public Marker addMarker(double x, double y) {
        String id = UUID.randomUUID().toString();
        js("""
                    component.markers = component.markers || {};
                    component.markers['$id'] = new maplibregl.Marker()
                            .setLngLat([$x, $y])
                            .addTo(map);
                    component.markers['$id'].getElement().id = '$id';
                """, Map.of("id", id, "x", x, "y", y));
        return new Marker(this, id, new Coordinate(x, y));
    }

    /**
     * Encodes the given string as a JavaScript string literal (including the
     * quotes), so that it can be safely substituted into JS templates regardless
     * of apostrophes, quotes, backslashes or line breaks in the value.
     */
    static String toJsString(String value) {
        return AbstractKebabCasedDto.mapper.writeValueAsString(value);
    }

    @Override
    protected VelocityContext getVelocityContext() {
        VelocityContext velocityContext = super.getVelocityContext();
        velocityContext.put("GeoJsonHelper", GeoJsonHelper.class);
        return velocityContext;
    }

    public void setCenter(double x, double y) {
        setCenter(new Coordinate(x, y));
    }

    public void fitTo(Geometry geom, double padding) {
        Envelope envelope = geom.getEnvelopeInternal();
        fitTo(envelope, padding);
    }

    public void fitTo(Envelope envelope, double padding) {
        fitTo("""
                    const bounds = new maplibregl.LngLatBounds(
                    [%s, %s], [%s, %s]);;
                    map.fitBounds(bounds, {padding: %s});
                """.formatted(envelope.getMinX(), envelope.getMinY(), envelope.getMaxX(), envelope.getMaxY(), padding));
    }

    private void fitTo(String envelope) {
        js(envelope);
    }

    public void flyTo(AnimationOptions flyToOptions) {
        js("map.flyTo(%s)".formatted(flyToOptions));
    }

    public void flyTo(double x, double y, Double zoom) {
        js("""
                    const opts = {
                        center: [%s, %s]                    
                    }
                    const z = %s;
                    if(z != null) {
                        opts.zoom = z;                   
                    }
                    map.flyTo(opts);
                """.formatted(x, y, zoom));
    }

    /**
     * Executes given JS in the context of the map component,
     * either right away, or right after initial loading is done. The result of the script is
     * returned also in the latter case, as a promise.
     *
     * @param js the JS to execute, map and component variables are initialized automatically.
     * @return
     */
    protected PendingJavaScriptResult js(String js, Map<String, Object> variables) {
        init();
        return velocityJs("""
                    const map = this.map;
                    const component = this;
                    const action = () => {
                        %s
                    };
                    if(!this.styleloaded) {
                        return new Promise(resolve => map.on('load', () => resolve(action())));
                    } else {
                        return action();
                    }
                """.formatted(js), variables);
    }

    protected PendingJavaScriptResult js(String js) {
        return js(js, Collections.emptyMap());
    }

    public void flyTo(Geometry geometry, double zoomLevel) {
        Point centroid = geometry.getCentroid();
        flyTo(centroid.getX(), centroid.getY(), zoomLevel);
    }

    public void flyTo(Geometry geometry) {
        Point centroid = geometry.getCentroid();
        flyTo(centroid.getX(), centroid.getY(), null);
    }

    String registerJsCallback(Runnable r) {
        String id = UUID.randomUUID().toString();
        jsCallbacks.put(id, r);
        return id;
    }

    void deregisterJsCallback(String id) {
        jsCallbacks.remove(id);
    }

    @ClientCallable
    private void jsCallback(String cbId) {
        jsCallbacks.get(cbId).run();
    }

    void registerLayer(String id, Layer layer) {
        idToLayer.put(id, layer);
    }

    /**
     * Adds a listener for map clicks. Rendered features are not included in the event.
     *
     * @param listener the listener
     */
    public void addMapClickListener(MapClickListener listener) {
        addMapClickListener(listener, false);
    }

    /**
     * Adds a listener for map clicks.
     *
     * @param listener                the listener
     * @param includeRenderedFeatures if true, the rendered features under the click point are
     *                                sent with the event, see {@link MapClickEvent#getRenderedFeatures()}.
     *                                Features are sent for all listeners as soon as any listener asks for them.
     */
    public void addMapClickListener(MapClickListener listener, boolean includeRenderedFeatures) {
        if (mapClickListeners == null) {
            mapClickListeners = new ArrayList<>();

            js("""
                    map.on("click", e => {
                        var evt = new Event("map-click");
                        const features = map.queryRenderedFeatures(e.point)
                        if(features[0]) {
                            evt.featureId = features[0].layer.id;
                        }
                        evt.lngLat = JSON.stringify(e.lngLat);
                        evt.point = JSON.stringify(e.point);
                        if (component.includeFeatures) {
                            %s
                            evt.features = JSON.stringify(collectFeatures(features, 25));
                        }
                        component.dispatchEvent(evt);
                    });
                                
                    """.formatted(COLLECT_FEATURES_JS));

            getElement().addEventListener("map-click", domEvent -> {
                        MapClickEvent mapClickEvent = new MapClickEvent(domEvent);
                        for (MapClickListener l : mapClickListeners) {
                            l.onClick(mapClickEvent);
                        }
                    }).addEventData("event.lngLat")
                    .addEventData("event.point")
                    .addEventData("event.featureId")
                    .addEventData("event.features");

        }
        mapClickListeners.add(listener);
        if (includeRenderedFeatures && !clickFeaturesRequested) {
            clickFeaturesRequested = true;
            js("component.includeFeatures = true;");
        }
    }

    private boolean clickFeaturesRequested;

    /**
     * JS helper defining {@code collectFeatures(features, max)}: converts MapLibre rendered
     * features to plain objects, de-duplicating by layer and properties. Contains no Velocity
     * special characters.
     */
    private static final String COLLECT_FEATURES_JS = """
            const collectFeatures = (feats, max) => {
                const seen = new Set();
                const out = [];
                for (const f of feats) {
                    const key = f.layer.id + '|' + JSON.stringify(f.properties);
                    if (seen.has(key)) continue;
                    seen.add(key);
                    let geometry = null;
                    try {
                        geometry = (f.toJSON ? f.toJSON() : f).geometry || null;
                    } catch (err) {
                        geometry = null;
                    }
                    out.push({layer: f.layer.id, source: f.source, sourceLayer: f.sourceLayer || '',
                        properties: f.properties, geometry: geometry});
                    if (out.length >= max) break;
                }
                return out;
            };
            """;

    private static final JsonMapper JSON = JsonMapper.builder().addModule(new ColorModule()).build();

    private static String toJson(Object value) {
        return JSON.writeValueAsString(value);
    }

    /**
     * Sets a layout property of a style layer, see the MapLibre style specification.
     *
     * @param layerId the id of the style layer
     * @param name    the property name, e.g. "visibility"
     * @param value   the value: number, string, boolean, or lists/maps for expressions
     */
    public void setLayoutProperty(String layerId, String name, Object value) {
        js("map.setLayoutProperty($layerId, $name, $value);",
                Map.of("layerId", toJson(layerId), "name", toJson(name), "value", toJson(value)));
    }

    /**
     * Sets a paint property of a style layer, see the MapLibre style specification.
     *
     * @param layerId the id of the style layer
     * @param name    the property name, e.g. "raster-opacity"
     * @param value   the value: number, string, boolean, or lists/maps for expressions
     */
    public void setPaintProperty(String layerId, String name, Object value) {
        js("map.setPaintProperty($layerId, $name, $value);",
                Map.of("layerId", toJson(layerId), "name", toJson(name), "value", toJson(value)));
    }

    /**
     * Sets the zoom range in which a style layer is shown, see the {@code minzoom} and
     * {@code maxzoom} properties of the style layers. Handy to modify layers of a base style
     * loaded from a URL.
     *
     * @param layerId the id of the style layer
     * @param minZoom the minimum zoom level (inclusive)
     * @param maxZoom the maximum zoom level (exclusive); use 24 for no limit
     */
    public void setLayerZoomRange(String layerId, double minZoom, double maxZoom) {
        js("map.setLayerZoomRange($layerId, $minZoom, $maxZoom);",
                Map.of("layerId", toJson(layerId), "minZoom", toJson(minZoom), "maxZoom", toJson(maxZoom)));
    }

    /**
     * Sets the minimum zoom level of a style layer, keeping its maximum zoom level.
     *
     * @param layerId the id of the style layer
     * @param minZoom the minimum zoom level (inclusive)
     */
    public void setLayerMinZoom(String layerId, double minZoom) {
        js("""
                const maxZoom = map.getLayer($layerId).maxzoom ?? 24;
                map.setLayerZoomRange($layerId, $minZoom, maxZoom);
                """, Map.of("layerId", toJson(layerId), "minZoom", toJson(minZoom)));
    }

    /**
     * Sets the maximum zoom level of a style layer, keeping its minimum zoom level.
     *
     * @param layerId the id of the style layer
     * @param maxZoom the maximum zoom level (exclusive)
     */
    public void setLayerMaxZoom(String layerId, double maxZoom) {
        js("""
                const minZoom = map.getLayer($layerId).minzoom ?? 0;
                map.setLayerZoomRange($layerId, minZoom, $maxZoom);
                """, Map.of("layerId", toJson(layerId), "maxZoom", toJson(maxZoom)));
    }

    /**
     * Applies every property set in the given DTO as a paint property of a style layer.
     *
     * @param layerId the id of the style layer
     * @param paint   the paint properties
     */
    public void setPaint(String layerId, PaintProperties paint) {
        js("Object.entries($paint).forEach(([k, v]) => map.setPaintProperty($layerId, k, v));",
                Map.of("layerId", toJson(layerId), "paint", AbstractKebabCasedDto.mapper.writeValueAsString(paint)));
    }

    /**
     * Applies every property set in the given DTO as a layout property of a style layer.
     *
     * @param layerId the id of the style layer
     * @param layout  the layout properties
     */
    public void setLayout(String layerId, LayoutProperties layout) {
        js("Object.entries($layout).forEach(([k, v]) => map.setLayoutProperty($layerId, k, v));",
                Map.of("layerId", toJson(layerId), "layout", AbstractKebabCasedDto.mapper.writeValueAsString(layout)));
    }

    /**
     * Gets a handle to a style layer, any layer of the style qualifies including the ones of a
     * style loaded from a URL. The layer is not checked to exist, operations on a missing layer
     * fail on the client side.
     *
     * @param layerId the id of the style layer
     * @return the layer handle
     */
    public Layer getLayer(String layerId) {
        Layer layer = idToLayer.get(layerId);
        return layer != null ? layer : new Layer(layerId, this);
    }

    /**
     * Shows or hides a style layer.
     *
     * @param layerId the id of the style layer
     * @param visible true to show, false to hide
     */
    public void setLayerVisible(String layerId, boolean visible) {
        setLayoutProperty(layerId, "visibility", visible ? "visible" : "none");
    }

    /**
     * Shows or hides all style layers whose id starts with the given prefix. Handy for layers
     * coming from a style JSON. The matching is done on the client side.
     *
     * @param layerIdPrefix the id prefix
     * @param visible       true to show, false to hide
     */
    public void setLayersVisibleByPrefix(String layerIdPrefix, boolean visible) {
        js("""
                const prefix = $prefix;
                map.getStyle().layers
                    .filter(l => l.id.startsWith(prefix))
                    .forEach(l => map.setLayoutProperty(l.id, 'visibility', $visibility));
                """, Map.of("prefix", toJson(layerIdPrefix), "visibility", toJson(visible ? "visible" : "none")));
    }

    /**
     * Queries the rendered features at the given coordinate, topmost first. Checks exactly the
     * point, without a tolerance.
     *
     * @param coordinate the coordinate (lng, lat)
     * @param callback   called with the features, once the style is loaded
     * @see RenderedFeature
     */
    public void queryRenderedFeatures(Coordinate coordinate, SerializableConsumer<List<RenderedFeature>> callback) {
        queryRenderedFeatures(coordinate, 0, callback);
    }

    /**
     * Queries the rendered features at the given coordinate, topmost first.
     *
     * @param coordinate  the coordinate (lng, lat)
     * @param pixelRadius 0 to query exactly the point, otherwise a box of +-pixelRadius pixels
     *                    around the point
     * @param callback    called with the features, once the style is loaded
     * @param layerIds    optional ids of style layers to limit the query to (layers not in the
     *                    style are ignored)
     * @see RenderedFeature
     */
    public void queryRenderedFeatures(Coordinate coordinate, int pixelRadius,
                                      SerializableConsumer<List<RenderedFeature>> callback, String... layerIds) {
        Map<String, Object> vars = new HashMap<>();
        vars.put("lng", Double.toString(coordinate.x));
        vars.put("lat", Double.toString(coordinate.y));
        vars.put("radius", Integer.toString(Math.max(0, pixelRadius)));
        vars.put("layerIds", toJson(layerIds == null ? new String[0] : layerIds));
        js(COLLECT_FEATURES_JS + """
                const p = map.project([$lng, $lat]);
                const r = $radius;
                const wanted = $layerIds;
                const options = {};
                if (wanted.length) {
                    options.layers = wanted.filter(id => map.getLayer(id));
                    if (!options.layers.length) {
                        return "[]";
                    }
                }
                const geom = r > 0 ? [[p.x - r, p.y - r], [p.x + r, p.y + r]] : p;
                return JSON.stringify(collectFeatures(map.queryRenderedFeatures(geom, options), 100));
                """, vars).then(String.class, json -> callback.accept(RenderedFeature.parseList(json)));
    }

    /**
     * Reads the layers of the style of the map, from the bottom up, once the style is loaded.
     * Includes the layers of a style loaded from a URL and the layers added with the Java API
     * before this call. Handy for modifying a base style based on what it contains, e.g. to find
     * the layer to insert new layers below.
     *
     * @return the layers in drawing order
     */
    public CompletableFuture<List<StyleLayerInfo>> getStyleLayers() {
        var res = new CompletableFuture<List<StyleLayerInfo>>();
        js("""
                return JSON.stringify(map.getStyle().layers.map(l => ({
                    id: l.id, type: l.type, source: l.source, sourceLayer: l['source-layer'],
                    minzoom: l.minzoom, maxzoom: l.maxzoom, paint: l.paint, layout: l.layout,
                    filter: l.filter
                })));
                """).then(String.class, json -> res.complete(StyleLayerInfo.parseList(json)));
        return res;
    }

    /**
     * Reads the layers of the style of the map, see {@link #getStyleLayers()}.
     *
     * @param callback called with the layers in drawing order, once the style is loaded
     */
    public void getStyleLayers(SerializableConsumer<List<StyleLayerInfo>> callback) {
        getStyleLayers().thenAccept(callback);
    }

    public void fitBounds(Geometry geometry) {
        this.fitBounds(geometry, new FitBoundsOptions(){{
            // Not sure why this used to be a default, TODO consider removing.
            setPadding(20);
        }});
    }

    public void fitBounds(Geometry geometry, FitBoundsOptions options) {
        String geojson = new GeoJsonWriter().write(geometry.getEnvelope().getBoundary());
        js("""
                const bbox = $bbox;
                const b = new maplibregl.LngLatBounds(bbox.coordinates[0],bbox.coordinates[1]);
                bbox.coordinates.forEach(c => {
                    b.extend([c[0],c[1]]);
                });
                const options = $options;
                map.fitBounds(b, options);
                """, Map.of("bbox", geojson, "options", options));
    }

    public void addMoveEndListener(MoveEndListener listener) {
        if (moveEndListeners == null) {
            moveEndListeners = new ArrayList<>();
            js("""
                    map.on("moveend", e => {
                        var evt = new Event("map-moveend");
                        evt.viewport = component.getViewPort();
                        evt.zoom = map.getZoom();
                        component.dispatchEvent(evt);
                    });
                    """);

            getElement().addEventListener("map-moveend", domEvent -> {
                        MoveEndEvent event = new MoveEndEvent(domEvent);
                        this.zoomLevel = event.getZoomLevel();
                        this.center = event.getViewPort().center.getCoordinate();
                        this.lastKnownViewPort = event.getViewPort().getBounds();
                        for (MoveEndListener l : moveEndListeners) {
                            l.onMove(event);
                        }
                    })
                    .addEventData("event.viewport")
                    .addEventData("event.zoom")
                    .debounce(150); // resizing may cause a ton of events, do a bit of debouncing
        }
        moveEndListeners.add(listener);
    }

    /**
     * Detects current view port details.
     *
     * @return viewport details
     */
    public CompletableFuture<ViewPort> getViewPort() {
        var res = new CompletableFuture<ViewPort>();
        // TODO fix with proper Json Mapping with Jackson
        getElement().callJsFunction("getViewPort")
                .then(JsonNode.class,
                        jso -> res.complete(ViewPort.of(jso)));
        return res;
    }

    public void fitToContent() {
        List<Geometry> geometries = new ArrayList<>();
        idToLayer.values().forEach(layer -> {
            if(layer instanceof GeometryLayer gm) {
                geometries.add(gm.getGeometry());
            }
        });
        if (geometries.size() > 0) {
            try {
                Envelope env = geometries.get(0).getEnvelopeInternal();
                for (Geometry g : geometries) {
                    if (g != null) {
                        env.expandToInclude(g.getEnvelopeInternal());
                    }
                }
                fitTo(env, 20);
            } catch (Exception e) {

                e.printStackTrace();
            }
        }
    }

    public void removeAll() {
        ArrayList<Layer> layers = new ArrayList<>(this.idToLayer.values());
        layers.forEach(l -> removeLayer(l));
    }

    /**
     * Removes all current styles and layers and inits the map with given style URL
     *
     * @param styleUrl the styleUrl
     */
    public void setStyle(String styleUrl) {
        removeAll();
        js("""
                map.setStyle($style);
                """, Map.of("style", toJsString(styleUrl)));
    }

    public void setCursor(String crosshair) {
        js("map.getCanvas().style.cursor = $cursor;", Map.of("cursor", toJsString(crosshair)));
    }

    public void setInteractive(boolean interactive) {
        if(initialized) {
            throw new IllegalStateException("Interactivity must be defined before first draw");
        }
        this.interactive = interactive;
        // TODO figure out if there is a way to configure dynamically
    }

    /**
     * Enables cooperative gestures. When enabled, the map requires
     * Ctrl+scroll to zoom and touch with two fingers to pan on touch devices.
     * This is useful when the map is embedded in a scrollable page.
     *
     * @param cooperativeGestures true to enable cooperative gestures
     */
    public void setCooperativeGestures(boolean cooperativeGestures) {
        if(initialized) {
            throw new IllegalStateException("Cooperative gestures must be defined before first draw");
        }
        this.cooperativeGestures = cooperativeGestures;
    }

    public interface MoveEndListener {
        void onMove(MoveEndEvent event);
    }

    public interface MapClickListener {

        public void onClick(MapClickEvent event);

    }

    public record ViewPort(Point southWest, Point northEast, Point center, double bearing, double pitch) {


        public static ViewPort of(JsonNode o) {
            var southWest = gf.createPoint(new Coordinate(
                    o.get("sw").get("lng").asDouble(),
                    o.get("sw").get("lat").asDouble()));
            double nelat = o.get("ne").get("lat").asDouble();
            double nelng = o.get("ne").get("lng").asDouble();
            var northEast = gf.createPoint(new Coordinate(nelng, nelat));
            double clat = o.get("c").get("lat").asDouble();
            double clng = o.get("c").get("lng").asDouble();
            return new ViewPort(southWest, northEast, gf.createPoint(new Coordinate(clng, clat)), o.get("bearing").asDouble(), o.get("pitch").asDouble());
        }

        public Polygon getBounds() {
            // 4326
            // TODO this will most likely now not be perfect if bearing/pitch
            // is used, would need some math...
            Coordinate[] shell = new Coordinate[5];
            shell[0] = southWest.getCoordinate();
            shell[4] = southWest.getCoordinate();
            shell[2] = northEast.getCoordinate();
            shell[1] = new Coordinate(southWest.getX(), northEast.getY());
            shell[3] = new Coordinate(northEast.getX(), southWest.getY());
            return gf.createPolygon(shell);

        }

    }

    public class MoveEndEvent {

        ViewPort viewPort;
        double zoomLevel;

        public MoveEndEvent(DomEvent domEvent) {
            this.viewPort = ViewPort.of(domEvent.getEventData().get("event.viewport"));
            this.zoomLevel = domEvent.getEventData().get("event.zoom").asDouble();
            MapLibre.this.zoomLevel = this.zoomLevel;
        }

        public ViewPort getViewPort() {
            return viewPort;
        }

        public double getZoomLevel() {
            return zoomLevel;
        }

        @Override
        public String toString() {
            return "MoveEndEvent{" +
                    "viewPort=" + viewPort +
                    '}';
        }
    }

    public class MapClickEvent {
        private final Coordinate coordinate;
        private final Coordinate pixelCoordinate;
        private Layer layer;
        private List<RenderedFeature> renderedFeatures = List.of();

        public MapClickEvent(DomEvent domEvent) {
            if (domEvent.getEventData().has("event.features")) {
                this.renderedFeatures = RenderedFeature.parseList(
                        domEvent.getEventData().get("event.features").asString());
            }
            if (domEvent.getEventData().has("event.featureId")) {
                String fId = domEvent.getEventData().get("event.featureId").asString();
                this.layer = idToLayer.get(fId);
            }
            // TODO refactor to use new proper mapping somehow
            LngLatRecord ll = AbstractKebabCasedDto.mapper.readValue(
                    domEvent.getEventData().get("event.lngLat").asString(), LngLatRecord.class);
            PointRecord p = AbstractKebabCasedDto.mapper.readValue(
                    domEvent.getEventData().get("event.point").asString(), PointRecord.class);
            this.coordinate = new Coordinate(ll.lng, ll.lat);
            this.pixelCoordinate = new Coordinate(p.x, p.y);
        }

        public Coordinate getCoordinate() {
            return coordinate;
        }

        public Point getPoint() {
            return MapLibre.gf.createPoint(coordinate);
        }

        /**
         * @return the click position in pixels relative to the map
         */
        public Coordinate getPixelCoordinate() {
            return pixelCoordinate;
        }

        /**
         * @return the rendered features under the click point, topmost first, or an empty list
         * if the listener was not added with includeRenderedFeatures
         */
        public List<RenderedFeature> getRenderedFeatures() {
            return renderedFeatures;
        }

        public Layer getLayer() {
            return layer;
        }

        record LngLatRecord(double lng, double lat) {
        }

        record PointRecord(double x, double y) {
        }
    }

    public Polygon getLastKnownViewPort() {
        return lastKnownViewPort;
    }
}
