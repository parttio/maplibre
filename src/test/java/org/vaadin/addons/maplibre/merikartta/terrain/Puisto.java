package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.FillPaint;

/**
 * Park (puisto) in yellow.
 */
public class Puisto extends KohdeluokkaAlue {

    /**
     * @param sourceLayer one of {@link KohdeluokkaAlue#SOURCE_LAYERS}
     */
    public Puisto(String sourceLayer) {
        super("puisto", sourceLayer, Kohdeluokka.PUISTO);
        setPaint(new FillPaint(HexColor.of("#FDF27C")));
    }
}
