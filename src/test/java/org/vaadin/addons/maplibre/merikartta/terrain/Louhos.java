package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.FillPaint;

/**
 * Quarry (louhos) in light gray.
 */
public class Louhos extends KohdeluokkaAlue {

    /**
     * @param sourceLayer one of {@link KohdeluokkaAlue#SOURCE_LAYERS}
     */
    public Louhos(String sourceLayer) {
        super("louhos", sourceLayer, Kohdeluokka.LOUHOS);
        setPaint(new FillPaint(HexColor.of("#dde5dd")));
    }
}
