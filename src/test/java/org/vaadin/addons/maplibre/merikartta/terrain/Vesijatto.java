package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.FillPaint;
import org.vaadin.addons.maplibre.merikartta.layers.MeriSprite;

/**
 * Open flood land (avoin vesijättö) as yellow-orange stripes like on MML's raster terrain map. The pattern is in the nautical sprite.
 */
public class Vesijatto extends KohdeluokkaAlue {

    /**
     * @param sourceLayer one of {@link KohdeluokkaAlue#SOURCE_LAYERS}
     */
    public Vesijatto(String sourceLayer) {
        super("vesijatto", sourceLayer, Kohdeluokka.AVOIN_VESIJATTO);
        setPaint(new FillPaint() {{
            setFillPattern(MeriSprite.MERI + ":varvikko");
        }});
    }
}
