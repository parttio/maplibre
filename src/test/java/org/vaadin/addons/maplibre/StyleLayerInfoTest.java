package org.vaadin.addons.maplibre;

import org.junit.jupiter.api.Test;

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
    void emptyOrMissingResult() {
        assertTrue(StyleLayerInfo.parseList(null).isEmpty());
        assertTrue(StyleLayerInfo.parseList("").isEmpty());
        assertTrue(StyleLayerInfo.parseList("[]").isEmpty());
    }
}
