package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.FillPaint;
import org.vaadin.addons.maplibre.merikartta.layers.MeriSprite;

/**
 * Open forest land (felling areas) as green stripes like on MML's raster terrain map. The pattern is in the nautical sprite.
 */
public class Avoinmetsamaa extends KohdeluokkaAlue {

    /**
     * @param sourceLayer one of {@link KohdeluokkaAlue#SOURCE_LAYERS}
     */
    public Avoinmetsamaa(String sourceLayer) {
        super("avoinmetsamaa", sourceLayer, Kohdeluokka.AVOIN_METSAMAA);
        setPaint(new FillPaint() {{
            setFillPattern(MeriSprite.MERI + ":avoinmetsamaa");
        }});
    }
}
