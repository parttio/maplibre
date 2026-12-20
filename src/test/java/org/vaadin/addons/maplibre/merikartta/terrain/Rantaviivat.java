package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.LayerDefinition;
import java.util.List;

/**
 * The shorelines and the stony shallows of the terrain style. They are drawn above the depth and
 * fairway areas of the nautical chart, which would otherwise cover them.
 */
public final class Rantaviivat {

    private Rantaviivat() {
    }

    /**
     * @return the layers from the bottom up
     */
    public static List<LayerDefinition> create() {
        return List.of(
                new Vesikivikko(),
                new VedenReuna(),
                new VedenReunaEpaselva(),
                new Allasreuna());
    }
}
