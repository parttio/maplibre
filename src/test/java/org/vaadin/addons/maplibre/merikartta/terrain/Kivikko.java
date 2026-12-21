package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.FillPaint;

/**
 * Boulder fields (kivikko, e.g. the tops of the fells) in the same gray as {@link Kallioalue}, as in MML's style.
 */
public class Kivikko extends KohdeluokkaAlue {

    /**
     * @param sourceLayer one of {@link KohdeluokkaAlue#SOURCE_LAYERS}
     */
    public Kivikko(String sourceLayer) {
        super("kivikko", sourceLayer, Kohdeluokka.KIVIKKO);
        setPaint(new FillPaint(HexColor.of("#c6c6c6")));
    }
}
