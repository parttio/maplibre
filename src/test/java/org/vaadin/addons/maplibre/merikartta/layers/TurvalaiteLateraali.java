package org.vaadin.addons.maplibre.merikartta.layers;

import in.virit.color.HexColor;
import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.dto.CirclePaint;
import org.vaadin.addons.maplibre.dto.expressions.CaseExpression;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.InList;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.dto.expressions.When;
import org.vaadin.addons.maplibre.dto.expressions.ZoomStep;

/**
 * Lateral marks as circles: green for the starboard side, red for the port side.
 */
public class TurvalaiteLateraali extends MeriSourceCircleLayer {

    public TurvalaiteLateraali() {
        super("turvalaite-lateraali", Turvalaite.SOURCE_LAYER, 12);
        setFilter(InList.property("symboli", Turvalaitesymbolit.lateraalit()));
        setPaint(new CirclePaint() {{
            setCircleRadius(Interpolate.exponential(1.55).zoom(new ZoomStep(6, 0.5), new ZoomStep(20, 40)));
            setCircleColor(new CaseExpression(new RgbColor(255, 0, 0),
                    new When(InList.property("symboli", Turvalaitesymbolit.LATERAALI_VIHREA), new RgbColor(0, 255, 0))));
            setCircleStrokeColor(HexColor.of("#000080"));
            setCircleStrokeWidth(1.5);
        }});
    }
}
