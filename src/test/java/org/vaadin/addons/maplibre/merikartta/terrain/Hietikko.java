package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.FillPaint;

/**
 * Sand (hietikko) in pale yellow.
 */
public class Hietikko extends KohdeluokkaAlue {

    /**
     * @param sourceLayer one of {@link KohdeluokkaAlue#SOURCE_LAYERS}
     */
    public Hietikko(String sourceLayer) {
        super("hietikko", sourceLayer, Kohdeluokka.HIETIKKO);
        setPaint(new FillPaint(HexColor.of("#e8e8b0")));
    }
}
