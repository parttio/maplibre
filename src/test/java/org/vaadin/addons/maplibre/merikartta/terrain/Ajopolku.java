package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.LinePaint;

/**
 * Track (ajopolku): dashed black line.
 */
public class Ajopolku extends TerrainLineLayer {

    public Ajopolku() {
        super("mk-ajopolku", MmlSourceLayers.LIIKENNE, TerrainStyle.TERRAIN_ZOOM);
        setFilter(Kohdeluokka.in(Kohdeluokka.AJOPOLKU));
        setPaint(new LinePaint() {{
            setLineColor(new RgbColor(14, 14, 14));
            setLineDasharray(8, 2);
            setLineWidth(RoadWidth.of(6, 0.7, 20, 20));
        }});
    }
}
