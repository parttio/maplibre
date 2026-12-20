package org.vaadin.addons.maplibre;

import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.io.geojson.GeoJsonReader;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * A feature rendered on the map, as returned by MapLibre's {@code queryRenderedFeatures}.
 * <p>
 * Note that the geometry is what the map has loaded: it is clipped to tiles (and possibly
 * simplified for the zoom level), so it is not necessarily the complete original geometry.
 * Features split over several tiles are de-duplicated by layer and properties, so only one
 * piece of the geometry is returned.
 *
 * @param layerId     the id of the style layer
 * @param source      the id of the source
 * @param sourceLayer the source layer for vector tile sources, otherwise an empty string
 * @param properties  the feature properties as String, Number or Boolean values
 * @param geometry    the geometry (lng/lat), or null if it could not be read
 */
public record RenderedFeature(String layerId, String source, String sourceLayer,
                              Map<String, Object> properties, Geometry geometry) {

    private static final JsonMapper JSON = JsonMapper.builder().build();

    static List<RenderedFeature> parseList(String json) {
        List<RenderedFeature> features = new ArrayList<>();
        if (json == null || json.isBlank()) {
            return features;
        }
        GeoJsonReader reader = new GeoJsonReader();
        for (JsonNode f : JSON.readTree(json)) {
            Map<String, Object> props = new LinkedHashMap<>();
            JsonNode p = f.get("properties");
            if (p != null && p.isObject()) {
                p.properties().forEach(e -> props.put(e.getKey(), toValue(e.getValue())));
            }
            Geometry geometry = null;
            JsonNode g = f.get("geometry");
            if (g != null && g.isObject()) {
                try {
                    geometry = reader.read(g.toString());
                } catch (Exception e) {
                    geometry = null;
                }
            }
            features.add(new RenderedFeature(text(f, "layer"), text(f, "source"), text(f, "sourceLayer"),
                    props, geometry));
        }
        return features;
    }

    private static String text(JsonNode n, String field) {
        JsonNode v = n.get(field);
        return v == null || v.isNull() ? "" : v.asString();
    }

    private static Object toValue(JsonNode v) {
        if (v.isNull()) {
            return null;
        } else if (v.isBoolean()) {
            return v.asBoolean();
        } else if (v.isNumber()) {
            return v.numberValue();
        } else if (v.isString()) {
            return v.asString();
        }
        return v.toString();
    }
}
