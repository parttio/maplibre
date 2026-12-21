package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.Color;
import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.MapLibre;
import org.vaadin.addons.maplibre.StyleLayerInfo;
import org.vaadin.addons.maplibre.dto.BackgroundPaint;
import org.vaadin.addons.maplibre.dto.LayerDefinition;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.Expression;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.dto.expressions.Match;
import org.vaadin.addons.maplibre.dto.expressions.Not;
import org.vaadin.addons.maplibre.dto.expressions.RawExpression;
import org.vaadin.addons.maplibre.dto.expressions.Step;
import org.vaadin.addons.maplibre.merikartta.layers.MeriSprite;
import org.vaadin.addons.maplibre.merikartta.layers.MmlBaseMapLayers;
import org.vaadin.addons.maplibre.merikartta.layers.Vaylaalue;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The terrain map style (maastokarttatyyli) on own vector tiles of the Finnish topographic database
 * ({@link MtkSource}) from zoom level {@link #TERRAIN_ZOOM} on, MML's background map below that.
 * MML's own land area, road and building layers end at that zoom level, the background is the
 * {@link #FOREST} color and the layers of this package take over. The layers of the background map
 * that continue on the close zoom levels (water, place names) read the own tiles from that zoom
 * level on: they are split into a copy for each source. The colors and lines are ported from the
 * old fishing map ({@code finnishterrainmap} package) but select the features by the feature class
 * ({@link Kohdeluokka}) as the tiles group them to fewer layers.
 * <p>
 * Below {@link #KAYRA_ZOOM} the contours are generalized ones from a separate source
 * ({@link KorkeusSource}).
 * <p>
 * The forest is not drawn as an area, it is the background color and the other land use areas are
 * drawn on top of it.
 * <p>
 * The style needs to know the layers of the background map (which ones to end, where to insert the
 * new ones), so the layers are added when the style has loaded, which is after the layers added
 * to the map synchronously at the time of the call. The place of every layer is an existing layer
 * though, so the final order of the layers does not depend on that: the area layers and the
 * generalized contours go below the shoreline of the water areas, the line and symbol layers above
 * the streams of the base map, and the {@link Rantaviivat} above the fairway areas of the nautical chart.
 */
public class TerrainStyle {

    /** The zoom level from which MML's own base map is replaced by this terrain style on the own tiles. */
    public static final int TERRAIN_ZOOM = 10;

    /** The zoom level from which the contours come from the topographic database tiles, below from {@link KorkeusSource}. */
    public static final int KAYRA_ZOOM = 12;

    /** The color of the forest (= the background), lighter than MML's own. */
    public static final Color FOREST = HexColor.of("#eef5e6");

    /** The layers of MML's base map that stay visible also on the close zoom levels: water and names. */
    private static final Set<String> KEPT_BASE_LAYERS = Set.of(MmlBaseMapLayers.WATER, MmlBaseMapLayers.PLACE_NAMES,
            "nimisto-maasto-vedet", "nimisto", "nimisto_luonnopuistot", "nimisto_kunnat", "hallintorajat");

    /** MML's faint contour layer, replaced by the generalized contours. */
    private static final String MML_CONTOURS = "korkeus_viiva";

    /** The suffix of the ids of the copies of MML's layers that read the own tiles. */
    static final String OWN_SUFFIX = "-oma";

    /**
     * Applies the terrain style to the map once the style of the map has loaded. The map must show MML's
     * background map ({@link MmlBaseMapLayers}) and have the sources {@link MtkSource} and
     * {@link KorkeusSource} and the sprite {@link MeriSprite#MERI}. The {@link Rantaviivat} are placed
     * right above the fairway areas of the nautical chart, or on top of everything if the chart has
     * not been added.
     *
     * @param map the map
     */
    public void applyTo(MapLibre map) {
        map.getStyleLayers(layers -> apply(map, layers));
    }

    private void apply(MapLibre map, List<StyleLayerInfo> layers) {
        paintForestBackground(map, layers);
        useOwnTilesForBaseLayers(map, layers);
        map.getLayer(MML_CONTOURS).remove();
        TerrainAreas.create().forEach(layer -> map.addSourceLayer(layer, MmlBaseMapLayers.WATER_EDGE));
        String aboveStreams = LayerOrder.idAfter(layers, MmlBaseMapLayers.WATER_STREAMS);
        TerrainLines.create().forEach(layer -> map.addSourceLayer(layer, aboveStreams));
        String aboveFairways = LayerOrder.idAfter(layers, Vaylaalue.ID);
        Rantaviivat.create().forEach(layer -> map.addSourceLayer(layer, aboveFairways));
    }

    /** The background in the forest color on all zoom levels. */
    private void paintForestBackground(MapLibre map, List<StyleLayerInfo> layers) {
        layers.stream().filter(l -> MmlBaseMapLayers.BACKGROUND.equals(l.id())).findFirst().ifPresent(background -> {
            BackgroundPaint paint = new BackgroundPaint();
            paint.setBackgroundColor(FOREST);
            map.getLayer(background.id()).setPaint(paint);
        });
    }

    /**
     * MML's own layers, except the water, the names and the symbols, end at the terrain zoom level. The
     * shoreline of the water areas is kept as well: the edges of the terrain areas contain it only partly,
     * for example the edge of the rock and the sea is classified as an edge of the rock.
     */
    private static boolean endsAtTerrainZoom(StyleLayerInfo l) {
        return !"symbol".equals(l.type()) && !KEPT_BASE_LAYERS.contains(l.id())
                && !MmlBaseMapLayers.WATER_EDGE.equals(l.id()) && !MML_CONTOURS.equals(l.id());
    }

    /**
     * The layers of the background map source: the ones that end at the terrain zoom level stay as
     * they are, the others read the own tiles ({@link MtkSource}) from that zoom level on. A layer shown
     * also below it is split into two: the original until the terrain zoom level and a copy after it,
     * with the id suffix {@link #OWN_SUFFIX}. Done from the top down, so that the layer above each one
     * is already in its final place.
     */
    private void useOwnTilesForBaseLayers(MapLibre map, List<StyleLayerInfo> layers) {
        for (int i = layers.size() - 1; i >= 0; i--) {
            StyleLayerInfo l = layers.get(i);
            if (!MmlBaseMapLayers.SOURCE.equals(l.source()) || MML_CONTOURS.equals(l.id())) {
                continue;
            }
            double minZoom = l.minZoom() == null ? 0 : l.minZoom();
            double maxZoom = l.maxZoom() == null ? 24 : l.maxZoom();
            if (endsAtTerrainZoom(l) || maxZoom <= TERRAIN_ZOOM) {
                if (maxZoom > TERRAIN_ZOOM) {
                    map.getLayer(l.id()).setMaxZoom(TERRAIN_ZOOM);
                }
                continue;
            }
            String above = i + 1 < layers.size() ? layers.get(i + 1).id() : null;
            LayerDefinition own = l.toLayerDefinition();
            own.setSource(MtkSource.ID);
            if (minZoom >= TERRAIN_ZOOM) {
                // only on the close zoom levels: moved to the own tiles as such
                map.getLayer(l.id()).remove();
            } else {
                map.getLayer(l.id()).setMaxZoom(TERRAIN_ZOOM);
                own.setId(l.id() + OWN_SUFFIX);
                own.setMinZoom(TERRAIN_ZOOM);
                own.getSupplemental().remove("minzoom");
            }
            adjustNames(own);
            map.addSourceLayer(own, above);
        }
    }

    /** The town (48111) and municipality (48112) names among the place names of the own tiles. */
    private static final Expression KUNTA = new Match(new Get("kohdeluokka"))
            .whenAny(List.of(48111, 48112), true).otherwise(false);

    /**
     * In the place names of the topographic database the names of the towns and the municipalities
     * are settlement names among the others; in MML's tiles they are names of administrative areas on
     * their own bigger bold layer. The village names smaller than in MML's tiles (there are more of them).
     */
    @SuppressWarnings("unchecked")
    private static void adjustNames(LayerDefinition own) {
        Map<String, Object> layout = (Map<String, Object>) own.getSupplemental().get("layout");
        if (("nimisto_kunnat" + OWN_SUFFIX).equals(own.getId())) {
            own.setFilter(KUNTA);
            // towns (priority 1-2) bigger than the other municipalities
            layout.put("text-size", Interpolate.linear().zoomStops(
                    10, new Step(new Get("prioriteetti"), 22).from(3, 17),
                    14, new Step(new Get("prioriteetti"), 30).from(3, 24)));
        } else if (("nimisto" + OWN_SUFFIX).equals(own.getId())) {
            own.setFilter(new All(new Not(KUNTA), own.getFilter()));
            layout.put("text-size", Interpolate.linear().zoomStops(
                    10, RawExpression.of(List.of("interpolate", List.of("linear"), List.of("get", "prioriteetti"), 4, 13, 7, 10)),
                    14, RawExpression.of(List.of("interpolate", List.of("linear"), List.of("get", "prioriteetti"), 5, 20, 10, 12))));
        }
    }
}
