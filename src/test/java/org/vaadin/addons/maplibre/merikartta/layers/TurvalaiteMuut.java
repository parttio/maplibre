package org.vaadin.addons.maplibre.merikartta.layers;

import in.virit.color.HexColor;
import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.dto.CirclePaint;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.InList;
import org.vaadin.addons.maplibre.dto.expressions.Not;

/**
 * Aids to navigation that have no symbol of their own ({@link Turvalaitesymbolit#kasitellyt()}),
 * as small turquoise circles.
 */
public class TurvalaiteMuut extends MeriSourceCircleLayer {

    public TurvalaiteMuut() {
        super("turvalaite-muut", Turvalaite.SOURCE_LAYER, 13);
        setFilter(new Not(new InList(new Get("symboli"), Turvalaitesymbolit.kasitellyt())));
        setPaint(new CirclePaint() {{
            setCircleRadius(SizeByZoom.of(13, 2, 20, 10));
            setCircleColor(new RgbColor(0, 200, 200));
            setCircleStrokeColor(HexColor.of("#000080"));
            setCircleStrokeWidth(1);
        }});
    }
}
