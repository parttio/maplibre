package org.vaadin.addons.maplibre.merikartta.layers;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.SymbolPaint;
import org.vaadin.addons.maplibre.dto.expressions.Expression;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.ToStringExpression;

/**
 * Base class of the depth contour labels (the depth in meters, in the middle of the line).
 */
public abstract class SyvyyskayraNimio extends MeriSourceSymbolLayer {

    protected SyvyyskayraNimio(String id, int minZoom, Expression filter) {
        super(id, "syvyyskayra", minZoom);
        setFilter(filter);
        setLayout(new SymbolLayout() {{
            setSymbolPlacement(SymbolPlacement.lineCenter);
            setTextField(new ToStringExpression(new Get("syvyys")));
            setTextFont(MmlFonts.LIBERATION_SANS);
            setTextSize(SizeByZoom.of(10, 9, 20, 14));
        }});
        setPaint(new SymbolPaint() {{
            setTextColor(new RgbColor(100, 100, 200));
            setTextHaloColor(new RgbColor(255, 255, 255, 0.43));
            setTextHaloWidth(2);
        }});
    }
}
