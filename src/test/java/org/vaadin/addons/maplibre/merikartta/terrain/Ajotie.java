package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.Not;

/**
 * Drive ways and small roads without a road number as a thin black line.
 */
public class Ajotie extends TerrainLineLayer {

    public Ajotie() {
        super("mk-ajotie", MmlSourceLayers.LIIKENNE, TerrainStyle.TERRAIN_ZOOM);
        setFilter(new All(new Not(Numbered.roads()),
                Kohdeluokka.in(Kohdeluokka.AJOTIE, 12121, 12122, 12131, 12132)));
        setPaint(new LinePaint() {{
            setLineColor(new RgbColor(14, 14, 14));
            setLineWidth(RoadWidth.narrow(6, 0.7, 20, 20, 0.6));
        }});
    }
}
