package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;

/**
 * Auxiliary contour lines (apukäyrä) halfway between the contours, thin and dashed.
 */
public class Apukayra extends TerrainLineLayer {

    public Apukayra() {
        super("mk-apukayra", MmlSourceLayers.KORKEUS, TerrainStyle.TERRAIN_ZOOM);
        setFilter(new All(new EqualTo(new Get("kohdeluokka"), Kohdeluokka.KORKEUSKAYRA), Korkeus.moduloEquals(5000, 2500)));
        setPaint(new LinePaint() {{
            setLineColor(Interpolate.linear().zoomStops(12, new RgbColor(164, 50, 50, 0.0), 13, new RgbColor(164, 50, 50)));
            setLineWidth(Interpolate.linear().zoomStops(10, 0.04, 16, 1.7));
            setLineDasharray(4, 2);
        }});
    }
}
