package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.merikartta.layers.MeriSprite;

/**
 * Steep slope (jyrkänne) as a pattern along the line, the teeth on one side of the line. The pattern is
 * in the nautical sprite, the height of the pattern is the width of the line.
 */
public class Jyrkanne extends TerrainLineLayer {

    public Jyrkanne() {
        super("mk-jyrkanne", MmlSourceLayers.MAASTO_VIIVA, 13);
        setFilter(Kohdeluokka.in(Kohdeluokka.JYRKANNE));
        setPaint(new LinePaint() {{
            setLinePattern(MeriSprite.MERI + ":jyrkanne");
            setLineWidth(Interpolate.linear().zoomStops(13, 10, 15, 16, 17, 22));
        }});
    }
}
