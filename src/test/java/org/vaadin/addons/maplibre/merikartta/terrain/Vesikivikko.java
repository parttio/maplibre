package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.FillPaint;
import org.vaadin.addons.maplibre.merikartta.layers.MeriSprite;

/**
 * Stony shallows (vesikivikko) as a triangle pattern like on MML's raster map. Drawn above the
 * depth areas of the nautical chart, otherwise they would cover it. The pattern is in the
 * nautical sprite.
 */
public class Vesikivikko extends TerrainFillLayer {

    public Vesikivikko() {
        super("mk-vesikivikko", MmlSourceLayers.MAASTO_ALUE, 13);
        setFilter(Kohdeluokka.in(Kohdeluokka.VESIKIVIKKO));
        setPaint(new FillPaint() {{
            setFillPattern(MeriSprite.MERI + ":vesikivikko");
        }});
    }
}
