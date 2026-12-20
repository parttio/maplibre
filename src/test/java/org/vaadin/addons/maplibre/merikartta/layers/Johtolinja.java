package org.vaadin.addons.maplibre.merikartta.layers;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.LinePaint;

/**
 * Leading line (johtolinja, the lines of the leading marks): the whole line from the fairway to
 * the leading marks, dashed. Under the {@link Navigointilinja} the part outside the fairway shows
 * as an extension leading to the marks.
 */
public class Johtolinja extends MeriSourceLineLayer {

    public static final String SOURCE_LAYER = "johtolinja";

    public Johtolinja() {
        super(SOURCE_LAYER, SOURCE_LAYER, 11);
        setPaint(new LinePaint() {{
            setLineColor(new RgbColor(0, 120, 0, 0.9));
            setLineWidth(SizeByZoom.of(11, 0.6, 16, 1.5));
            setLineDasharray(6, 4);
        }});
    }
}
