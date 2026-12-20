package org.vaadin.addons.maplibre;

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
 */
public record StyleLayerInfo(String id, String type, String source, String sourceLayer,
                             Double minZoom, Double maxZoom,
                             Map<String, Object> paint, Map<String, Object> layout) {

    private static final JsonMapper JSON = JsonMapper.builder().build();

    static List<StyleLayerInfo> parseList(String json) {
        List<StyleLayerInfo> layers = new ArrayList<>();
        if (json == null || json.isBlank()) {
            return layers;
        }
        for (JsonNode l : JSON.readTree(json)) {
            layers.add(new StyleLayerInfo(text(l, "id"), text(l, "type"), text(l, "source"),
                    text(l, "sourceLayer"), number(l, "minzoom"), number(l, "maxzoom"),
                    map(l, "paint"), map(l, "layout")));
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

    private static Map<String, Object> map(JsonNode n, String field) {
        JsonNode v = n.get(field);
        if (v == null || !v.isObject()) {
            return Map.of();
        }
        return JSON.convertValue(v, new TypeReference<LinkedHashMap<String, Object>>() {
        });
    }
}
