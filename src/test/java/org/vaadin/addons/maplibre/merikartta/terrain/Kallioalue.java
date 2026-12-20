package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.FillPaint;

/**
 * Bare rock (kallioalue) in gray.
 */
public class Kallioalue extends KohdeluokkaAlue {

    /**
     * @param sourceLayer one of {@link KohdeluokkaAlue#SOURCE_LAYERS}
     */
    public Kallioalue(String sourceLayer) {
        super("kallioalue", sourceLayer, Kohdeluokka.KALLIO);
        setPaint(new FillPaint(HexColor.of("#c6c6c6")));
    }
}
