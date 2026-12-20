package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.FillPaint;

/**
 * Fill land (täytemaa) in sand yellow.
 */
public class Taytemaa extends KohdeluokkaAlue {

    /**
     * @param sourceLayer one of {@link KohdeluokkaAlue#SOURCE_LAYERS}
     */
    public Taytemaa(String sourceLayer) {
        super("taytemaa", sourceLayer, Kohdeluokka.TAYTEMAA);
        setPaint(new FillPaint(HexColor.of("#E8D9A5")));
    }
}
