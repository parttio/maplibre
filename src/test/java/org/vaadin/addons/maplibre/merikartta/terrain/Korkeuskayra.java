package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.CaseExpression;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.dto.expressions.When;

/**
 * Contour lines (korkeuskäyrä) every 5 meters in brown, fading in between zoom levels 12 and 13.
 * The main contours ({@link Korkeus#isJohtokayra()}, every 20 meters) are thicker.
 */
public class Korkeuskayra extends TerrainLineLayer {

    public Korkeuskayra() {
        super("mk-korkeuskayra", MmlSourceLayers.KORKEUS, TerrainStyle.TERRAIN_ZOOM);
        setFilter(new All(new EqualTo(new Get("kohdeluokka"), Kohdeluokka.KORKEUSKAYRA), Korkeus.moduloEquals(5000, 0)));
        setPaint(new LinePaint() {{
            setLineColor(Interpolate.linear().zoomStops(12, new RgbColor(164, 50, 50, 0.0), 13, new RgbColor(164, 50, 50)));
            setLineWidth(Interpolate.linear().zoomStops(
                    10, new CaseExpression(0.05, new When(Korkeus.isJohtokayra(), 0.1)),
                    16, new CaseExpression(2.0, new When(Korkeus.isJohtokayra(), 3.2))));
        }});
    }
}
