package org.vaadin.addons.maplibre;

import org.vaadin.addons.maplibre.dto.LayerDefinition;
import org.vaadin.addons.maplibre.dto.expressions.RawExpression;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * A style layer as it currently is in the style of the map, read from the client with
 * {@link MapLibre#getStyleLayers(com.vaadin.flow.function.SerializableConsumer)}. A snapshot, it
 * is not updated when the style changes.
 *
 * @param id          the id of the layer
 * @param type        the layer type, e.g. {@code fill}, {@code line}, {@code symbol} or {@code background}
 * @param source      the id of the source, or {@code null} for layers without one, such as the background
 * @param sourceLayer the source layer of a vector source, or {@code null}
 * @param minZoom     the {@code minzoom} of the layer, or {@code null} if not set
 * @param maxZoom     the {@code maxzoom} of the layer, or {@code null} if not set
 * @param paint       the paint properties by their style spec names ({@code line-color}...) with
 *                    raw JSON values: numbers, Strings, Booleans, Lists (expressions) and Maps; empty
 *                    if the layer has none
 * @param layout      the layout properties like {@code paint}
 * @param filter      the filter of the layer as raw JSON values (an expression or a legacy filter,
 *                    usually a List), or {@code null} if the layer has none; see
 *                    {@link RawExpression#of(Object)} to use it in typed expressions
 */
public record StyleLayerInfo(String id, String type, String source, String sourceLayer,
                             Double minZoom, Double maxZoom,
                             Map<String, Object> paint, Map<String, Object> layout, Object filter) {

    private static final JsonMapper JSON = JsonMapper.builder().build();

    /**
     * A layer without a filter.
     */
    public StyleLayerInfo(String id, String type, String source, String sourceLayer,
                          Double minZoom, Double maxZoom,
                          Map<String, Object> paint, Map<String, Object> layout) {
        this(id, type, source, sourceLayer, minZoom, maxZoom, paint, layout, null);
    }

    /**
     * A definition of the layer as it is, to add a modified copy of it to the map with
     * {@link MapLibre#addSourceLayer(LayerDefinition, String)}, e.g. the same layer reading another
     * source on some zoom levels:
     * <pre>{@code
     * LayerDefinition copy = info.toLayerDefinition();
     * copy.setId(info.id() + "-own");
     * copy.setSource("own");
     * copy.setMinZoom(10);
     * map.addSourceLayer(copy, nextLayerId);
     * }</pre>
     * The paint and layout properties are in {@link LayerDefinition#getSupplemental()} under
     * {@code paint} and {@code layout} (modifiable copies of {@link #paint()} and {@link #layout()}),
     * the filter in {@link LayerDefinition#getFilter()} as a {@link RawExpression}. A zoom range
     * with fractions goes to the supplemental properties ({@code minzoom}, {@code maxzoom}).
     *
     * @return a new layer definition with the properties of this layer
     */
    public LayerDefinition toLayerDefinition() {
        LayerDefinition definition = new LayerDefinition(id,
                LayerDefinition.LayerType.valueOf(type.replace("-", "_")));
        definition.setSource(source);
        definition.setSourceLayer(sourceLayer);
        setZoom(definition, "minzoom", minZoom, definition::setMinZoom);
        setZoom(definition, "maxzoom", maxZoom, definition::setMaxZoom);
        definition.setFilter(RawExpression.of(filter));
        if (!paint.isEmpty()) {
            definition.getSupplemental().put("paint", new LinkedHashMap<>(paint));
        }
        if (!layout.isEmpty()) {
            definition.getSupplemental().put("layout", new LinkedHashMap<>(layout));
        }
        return definition;
    }

    private static void setZoom(LayerDefinition definition, String name, Double zoom,
                                java.util.function.Consumer<Integer> setter) {
        if (zoom == null) {
            return;
        }
        if (zoom == Math.rint(zoom)) {
            setter.accept(zoom.intValue());
        } else {
            definition.getSupplemental().put(name, zoom);
        }
    }

    static List<StyleLayerInfo> parseList(String json) {
        List<StyleLayerInfo> layers = new ArrayList<>();
        if (json == null || json.isBlank()) {
            return layers;
        }
        for (JsonNode l : JSON.readTree(json)) {
            layers.add(new StyleLayerInfo(text(l, "id"), text(l, "type"), text(l, "source"),
                    text(l, "sourceLayer"), number(l, "minzoom"), number(l, "maxzoom"),
                    map(l, "paint"), map(l, "layout"), raw(l, "filter")));
        }
        return layers;
    }

    private static String text(JsonNode n, String field) {
        JsonNode v = n.get(field);
        return v == null || v.isNull() ? null : v.asString();
    }

    private static Double number(JsonNode n, String field) {
        JsonNode v = n.get(field);
        return v == null || !v.isNumber() ? null : v.doubleValue();
    }

    private static Object raw(JsonNode n, String field) {
        JsonNode v = n.get(field);
        return v == null || v.isNull() ? null : JSON.convertValue(v, Object.class);
    }

    private static Map<String, Object> map(JsonNode n, String field) {
        JsonNode v = n.get(field);
        if (v == null || !v.isObject()) {
            return Map.of();
        }
        return JSON.convertValue(v, new TypeReference<LinkedHashMap<String, Object>>() {
        });
    }
}
