package org.vaadin.addons.maplibre.merikartta;

import org.vaadin.addons.maplibre.MapLibre;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

/**
 * The nautical chart map, initially showing the Turku archipelago.
 *
 * @see MerikarttaStyle
 */
class MerikarttaMap extends MapLibre {

    MerikarttaMap(String styleJson) {
        super(new ByteArrayInputStream(styleJson.getBytes(StandardCharsets.UTF_8)));
        setCenter(22.2462, 60.1755);
        setZoomLevel(12);
    }
}
