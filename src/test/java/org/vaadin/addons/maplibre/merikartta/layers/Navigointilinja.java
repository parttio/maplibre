package org.vaadin.addons.maplibre.merikartta.layers;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.LinePaint;

/**
 * Navigation line (navigointilinja) of the fairway, a solid green line.
 */
public class Navigointilinja extends MeriSourceLineLayer {

    public Navigointilinja() {
        super("navigointilinja", "navigointilinja", 10);
        setPaint(new LinePaint() {{
            setLineColor(new RgbColor(0, 200, 0, 0.9));
            setLineWidth(SizeByZoom.of(10, 0.8, 16, 2.5));
        }});
    }
}
