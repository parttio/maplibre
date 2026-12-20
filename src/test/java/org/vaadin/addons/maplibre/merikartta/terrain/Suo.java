package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.FillPaint;

/**
 * Marsh with trees (suo), in blue-green.
 */
public class Suo extends KohdeluokkaAlue {

    /**
     * @param sourceLayer one of {@link KohdeluokkaAlue#SOURCE_LAYERS}
     */
    public Suo(String sourceLayer) {
        super("suo", sourceLayer, Kohdeluokka.SUO_HELPPOKULKUINEN_METSAINEN, Kohdeluokka.SUO_VAIKEAKULKUINEN_METSAINEN);
        setPaint(new FillPaint(HexColor.of("#BEECEC")));
    }
}
