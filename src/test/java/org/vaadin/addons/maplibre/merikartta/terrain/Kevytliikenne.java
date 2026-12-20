package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.LinePaint;

/**
 * Pedestrian and bicycle road: a medium thick dashed line (almost like the track on MML's raster map).
 */
public class Kevytliikenne extends TerrainLineLayer {

    public Kevytliikenne() {
        super("mk-kevytliikenne", MmlSourceLayers.LIIKENNE, 13);
        setFilter(Kohdeluokka.in(Kohdeluokka.KAVELY_JA_PYORATIE));
        setPaint(new LinePaint() {{
            setLineColor(new RgbColor(14, 14, 14));
            setLineDasharray(5, 2);
            setLineWidth(RoadWidth.of(6, 0.6, 20, 16));
        }});
    }
}
