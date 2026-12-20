package org.vaadin.addons.maplibre.merikartta.layers;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.LinePaint;

/**
 * The standard depth contours ({@link Syvyyskayrat#PAAKAYRAT}) as a thin solid line.
 */
public class Syvyyskayra extends MeriSourceLineLayer {

    static final RgbColor VARI = new RgbColor(109, 109, 184, 0.5);

    public Syvyyskayra() {
        super("syvyyskayra", "syvyyskayra", 12);
        setFilter(Syvyyskayrat.onPaakayra());
        setPaint(new LinePaint(VARI, 1.0));
    }
}
