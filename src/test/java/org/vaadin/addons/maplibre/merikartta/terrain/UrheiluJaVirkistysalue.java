package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.FillPaint;

/**
 * Sports and recreation area in light green.
 */
public class UrheiluJaVirkistysalue extends KohdeluokkaAlue {

    /**
     * @param sourceLayer one of {@link KohdeluokkaAlue#SOURCE_LAYERS}
     */
    public UrheiluJaVirkistysalue(String sourceLayer) {
        super("urheilujavirkistysalue", sourceLayer, Kohdeluokka.URHEILU_JA_VIRKISTYSALUE);
        setPaint(new FillPaint(HexColor.of("#d4efb3")));
    }
}
