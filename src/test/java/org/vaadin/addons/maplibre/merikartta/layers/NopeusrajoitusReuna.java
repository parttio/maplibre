package org.vaadin.addons.maplibre.merikartta.layers;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.LinePaint;

/**
 * Dashed edge of the speed limit areas.
 */
public class NopeusrajoitusReuna extends MeriSourceLineLayer {

    public NopeusrajoitusReuna() {
        super(Nopeusrajoitus.ID_PREFIX + "-reuna", Nopeusrajoitus.SOURCE_LAYER, 10);
        setPaint(new LinePaint() {{
            setLineColor(new RgbColor(130, 70, 180, 0.55));
            setLineWidth(SizeByZoom.of(10, 0.6, 16, 1.5));
            setLineDasharray(4, 3);
        }});
    }
}
