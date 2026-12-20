package org.vaadin.addons.maplibre.merikartta.layers;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.FillPaint;

/**
 * Fairway areas (väyläalueet) in translucent green.
 */
public class Vaylaalue extends MeriSourceFillLayer {

    public static final String ID = "vaylaalue";

    public Vaylaalue() {
        super(ID, "vaylaalue", 9);
        setPaint(new FillPaint(new RgbColor(117, 255, 57, 0.2)));
    }
}
