package org.vaadin.addons.maplibre.merikartta;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MerikarttaStyleTest {

    @Test
    void withoutKeyUsesProxy() {
        String style = MerikarttaStyle.json("", "https://mml.example/", "https://data.example/tiles");
        assertFalse(style.contains("api-key"));
        assertFalse(style.contains(MerikarttaStyle.MML_URL));
        assertTrue(style.contains("\"https://mml.example/vectortiles/glyphs/{fontstack}/{range}.pbf\""));
        assertTrue(style.contains("pmtiles://https://data.example/tiles/meri.pmtiles"));
        assertFalse(style.contains("{MERI_DATA_URL}"));
    }

    @Test
    void withKeyUsesMmlDirectly() {
        String style = MerikarttaStyle.json("abc", "https://mml.example", "https://data.example/tiles/");
        assertTrue(style.contains(MerikarttaStyle.MML_URL + "/vectortiles/glyphs/{fontstack}/{range}.pbf?api-key=abc"));
        assertFalse(style.contains("mml.example"));
        assertFalse(style.contains("{MML_API_KEY}"));
    }
}
