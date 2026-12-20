package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.LinePaint;

/**
 * Path (polku): a medium thick dashed line, like the pedestrian and bicycle road.
 */
public class Polku extends TerrainLineLayer {

    public Polku() {
        super("mk-polku", MmlSourceLayers.LIIKENNE, 13);
        setFilter(Kohdeluokka.in(Kohdeluokka.POLKU));
        setPaint(new LinePaint() {{
            setLineColor(new RgbColor(14, 14, 14));
            setLineDasharray(4, 2);
            setLineWidth(RoadWidth.of(6, 0.6, 20, 16));
        }});
    }
}
