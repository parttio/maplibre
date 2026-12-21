package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.FillPaint;

/**
 * Scrub (varvikko, the open fell areas) in flat yellow like MML's vector style on the small zoom levels
 * ({@code hsla(44, 100%, 83%, 0.84)}): stripes made the fells busy. Drawn first of the areas, so that
 * rocks, boulder fields and marshes lie on top of it.
 */
public class Varvikko extends KohdeluokkaAlue {

    /**
     * @param sourceLayer one of {@link KohdeluokkaAlue#SOURCE_LAYERS}
     */
    public Varvikko(String sourceLayer) {
        super("varvikko", sourceLayer, Kohdeluokka.VARVIKKO);
        setPaint(new FillPaint(new RgbColor(255, 232, 168, 0.84)));
    }
}
