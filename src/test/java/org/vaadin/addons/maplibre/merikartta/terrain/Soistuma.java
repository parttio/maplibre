package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.FillPaint;

/**
 * Wet ground (soistuma) in very light blue.
 */
public class Soistuma extends KohdeluokkaAlue {

    /**
     * @param sourceLayer one of {@link KohdeluokkaAlue#SOURCE_LAYERS}
     */
    public Soistuma(String sourceLayer) {
        super("soistuma", sourceLayer, Kohdeluokka.SOISTUMA);
        setPaint(new FillPaint(HexColor.of("#E6F4F5")));
    }
}
