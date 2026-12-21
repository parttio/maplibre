package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import java.util.List;

/**
 * Auxiliary contour lines (apukäyrä) halfway between the contours, thin and dashed.
 */
public class Apukayra extends TerrainLineLayer {

    public Apukayra() {
        super("mk-apukayra", MmlSourceLayers.KORKEUS, TerrainStyle.TERRAIN_ZOOM);
        setFilter(new All(new EqualTo(new Get("kohdeluokka"), Kohdeluokka.KORKEUSKAYRA), Korkeus.moduloEquals(5000, 2500)));
        setPaint(new LinePaint() {{
            setLineColor(Interpolate.linear().zoomStops(12, new RgbColor(164, 50, 50, 0.0), 13, new RgbColor(164, 50, 50)));
            setLineWidth(Interpolate.linear().zoomStops(10, 0.05, 16, 2.0));
            // in line widths: the gap twice the earlier width 1.7, the dash about 9 px on zoom level 16
            // (setLineDasharray takes only integers)
            getSupplemental().put("line-dasharray", List.of(4.5, 1.7));
        }});
    }
}
