package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.FillPaint;
import org.vaadin.addons.maplibre.merikartta.layers.MeriSprite;

/**
 * Scrub and open flood land (varvikko, avoin vesijättö) as yellow-orange stripes like on MML's raster terrain map. The pattern is in the nautical sprite.
 */
public class Varvikko extends KohdeluokkaAlue {

    /**
     * @param sourceLayer one of {@link KohdeluokkaAlue#SOURCE_LAYERS}
     */
    public Varvikko(String sourceLayer) {
        super("varvikko", sourceLayer, Kohdeluokka.VARVIKKO, Kohdeluokka.AVOIN_VESIJATTO);
        setPaint(new FillPaint() {{
            setFillPattern(MeriSprite.MERI + ":varvikko");
        }});
    }
}
