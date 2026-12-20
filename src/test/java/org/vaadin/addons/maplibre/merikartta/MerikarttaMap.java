package org.vaadin.addons.maplibre.merikartta;

import com.vaadin.flow.function.SerializableConsumer;
import org.vaadin.addons.maplibre.MapLibre;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * MapLibre with the few style helpers the merikartta view needs: toggling layer visibility and
 * querying the rendered features under a clicked point.
 */
class MerikarttaMap extends MapLibre {

    private static final JsonMapper JSON = JsonMapper.builder().build();

    /** A rendered feature: style layer, source and source layer, and its properties. */
    record RenderedFeature(String layer, String source, String sourceLayer, Map<String, String> properties) {
    }

    MerikarttaMap(InputStream styleJson) {
        super(styleJson);
    }

    /**
     * Shows or hides all style layers whose id starts with the given prefix.
     */
    void setLayersVisible(String layerIdPrefix, boolean visible) {
        js("""
                const prefix = '%s';
                map.getStyle().layers
                    .filter(l => l.id.startsWith(prefix))
                    .forEach(l => map.setLayoutProperty(l.id, 'visibility', '%s'));
                """.formatted(layerIdPrefix, visible ? "visible" : "none"));
    }

    /**
     * Queries the rendered features at the given coordinate (or within a few pixels of it, if
     * nothing is exactly under it), topmost first.
     */
    void queryRenderedFeatures(double lng, double lat, int max, SerializableConsumer<List<RenderedFeature>> callback) {
        js(String.format(Locale.ROOT, """
                const p = map.project([%s, %s]);
                const r = 6;
                let feats = map.queryRenderedFeatures(p);
                if (!feats.length) {
                    feats = map.queryRenderedFeatures([[p.x - r, p.y - r], [p.x + r, p.y + r]]);
                }
                const seen = new Set();
                const out = [];
                for (const f of feats) {
                    const key = f.layer.id + '|' + JSON.stringify(f.properties);
                    if (seen.has(key)) continue;
                    seen.add(key);
                    out.push({layer: f.layer.id, source: f.source, sourceLayer: f.sourceLayer || '', properties: f.properties});
                    if (out.length >= %d) break;
                }
                return JSON.stringify(out);
                """, lng, lat, max))
                .then(String.class, json -> callback.accept(parse(json)));
    }

    private static List<RenderedFeature> parse(String json) {
        List<RenderedFeature> features = new ArrayList<>();
        for (JsonNode f : JSON.readTree(json)) {
            Map<String, String> props = new LinkedHashMap<>();
            f.get("properties").properties().forEach(e -> props.put(e.getKey(), e.getValue().asString()));
            features.add(new RenderedFeature(f.get("layer").asString(), f.get("source").asString(),
                    f.get("sourceLayer").asString(), props));
        }
        return features;
    }
}
