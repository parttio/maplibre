package org.vaadin.addons.maplibre.merikartta.layers;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.SymbolPaint;
import org.vaadin.addons.maplibre.dto.expressions.Concat;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Has;
import org.vaadin.addons.maplibre.dto.expressions.NumberFormat;

/**
 * The true bearing of a leading line along the line, e.g. "356,7°".
 */
public class JohtolinjaSuunta extends MeriSourceSymbolLayer {

    public JohtolinjaSuunta() {
        super("johtolinja-suunta", Johtolinja.SOURCE_LAYER, 13);
        setFilter(new Has("suunta"));
        setLayout(new SymbolLayout() {{
            setSymbolPlacement(SymbolPlacement.line);
            setSymbolSpacing(600);
            setTextField(new Concat(new NumberFormat(new Get("suunta")).locale("fi").fractionDigits(1), "°"));
            setTextFont(MmlFonts.LIBERATION_SANS);
            setTextSize(SizeByZoom.of(13, 10, 17, 13));
            setTextOffset(0, -0.8);
        }});
        setPaint(new SymbolPaint() {{
            setTextColor(new RgbColor(0, 100, 0));
            setTextHaloColor(new RgbColor(255, 255, 255, 0.8));
            setTextHaloWidth(1.5);
        }});
    }
}
