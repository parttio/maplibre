package org.vaadin.addons.maplibre;

import org.junit.jupiter.api.Test;
import org.vaadin.addons.maplibre.dto.LayerDefinition;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.Has;
import org.vaadin.addons.maplibre.dto.expressions.Not;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Parsing of the style layer list returned by the client.
 */
public class StyleLayerInfoTest {

    @Test
    void parsesLayersInOrder() {
        List<StyleLayerInfo> layers = StyleLayerInfo.parseList("""
                [{"id":"background","type":"background","paint":{"background-color":"#dceacc"}},
                 {"id":"korkeus_viiva","type":"line","source":"taustakartta","sourceLayer":"korkeus",
                  "minzoom":11,"maxzoom":20.5,
                  "paint":{"line-width":["interpolate",["linear"],["zoom"],10,0.1,16,2]},
                  "layout":{"line-cap":"round"}}]
                """);
        assertEquals(2, layers.size());

        StyleLayerInfo background = layers.get(0);
        assertEquals("background", background.id());
        assertEquals("background", background.type());
        assertNull(background.source());
        assertNull(background.sourceLayer());
        assertNull(background.minZoom());
        assertNull(background.maxZoom());
        assertEquals("#dceacc", background.paint().get("background-color"));
        assertTrue(background.layout().isEmpty());

        StyleLayerInfo contour = layers.get(1);
        assertEquals("taustakartta", contour.source());
        assertEquals("korkeus", contour.sourceLayer());
        assertEquals(11.0, contour.minZoom());
        assertEquals(20.5, contour.maxZoom());
        assertEquals(List.of("interpolate", List.of("linear"), List.of("zoom"), 10, 0.1, 16, 2),
                contour.paint().get("line-width"));
        assertEquals(Map.of("line-cap", "round"), contour.layout());
    }

    @Test
    void parsesFilterAndCopiesLayer() {
        List<StyleLayerInfo> layers = StyleLayerInfo.parseList("""
                [{"id":"nimisto","type":"symbol","source":"taustakartta","sourceLayer":"nimisto",
                  "minzoom":6,"maxzoom":16.5,"filter":["==",["get","teema"],"Asutus"],
                  "paint":{"text-color":"#333"},"layout":{"text-size":12}}]
                """);
        StyleLayerInfo names = layers.get(0);
        assertEquals(List.of("==", List.of("get", "teema"), "Asutus"), names.filter());

        LayerDefinition copy = names.toLayerDefinition();
        copy.setId("nimisto-own");
        copy.setSource("own");
        copy.setMinZoom(10);
        copy.setFilter(new All(new Not(new Has("kunta")), copy.getFilter()));
        assertEquals("""
                {"filter":["all",["!",["has","kunta"]],["==",["get","teema"],"Asutus"]],"id":"nimisto-own","layout":{"text-size":12},"maxzoom":16.5,"minzoom":10,"paint":{"text-color":"#333"},"source":"own","source-layer":"nimisto","type":"symbol"}""",
                sorted(copy.toString()));
        assertEquals(16.5, names.toLayerDefinition().getSupplemental().get("maxzoom"));
        assertEquals(6, names.toLayerDefinition().getMinZoom());
    }

    /** The JSON with the keys of the top level object sorted, for comparing. */
    private static String sorted(String json) {
        JsonMapper mapper = JsonMapper.builder().enable(SerializationFeature.ORDER_MAP_ENTRIES_BY_KEYS).build();
        return mapper.writeValueAsString(mapper.readValue(json, java.util.TreeMap.class));
    }

    @Test
    void emptyOrMissingResult() {
        assertTrue(StyleLayerInfo.parseList(null).isEmpty());
        assertTrue(StyleLayerInfo.parseList("").isEmpty());
        assertTrue(StyleLayerInfo.parseList("[]").isEmpty());
    }
}
