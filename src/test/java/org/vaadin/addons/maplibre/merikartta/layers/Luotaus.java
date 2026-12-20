package org.vaadin.addons.maplibre.merikartta.layers;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.SymbolPaint;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.ToStringExpression;

/**
 * Soundings (luotaukset): measured depths as numbers.
 */
public class Luotaus extends MeriSourceSymbolLayer {

    public Luotaus() {
        super("luotaus", "luotaus", 12);
        setLayout(new SymbolLayout() {{
            setTextField(new ToStringExpression(new Get("syvyys")));
            setTextFont(MmlFonts.LIBERATION_SANS);
            setTextSize(SizeByZoom.of(10, 8, 20, 14));
            setTextRotationAlignment(TextRotationAlignment.map);
        }});
        setPaint(new SymbolPaint() {{
            setTextColor(new RgbColor(200, 100, 200, 0.7));
        }});
    }
}
