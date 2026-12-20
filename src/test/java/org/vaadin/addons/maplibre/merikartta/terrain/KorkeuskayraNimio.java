package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.SymbolPaint;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.Divide;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Round;
import org.vaadin.addons.maplibre.dto.expressions.ToStringExpression;
import org.vaadin.addons.maplibre.merikartta.layers.MmlFonts;

/**
 * The elevation labels of the main contours ({@link Korkeus#isJohtokayra()}) along the contour
 * lines, in meters. The halo has the color of the forest background.
 */
public class KorkeuskayraNimio extends TerrainSymbolLayer {

    private static final RgbColor BROWN = new RgbColor(164, 50, 50);

    public KorkeuskayraNimio() {
        super("mk-korkeuskayra-nimio", MmlSourceLayers.KORKEUS, 14);
        setFilter(new All(new EqualTo(new Get("kohdeluokka"), Kohdeluokka.KORKEUSKAYRA), Korkeus.isJohtokayra()));
        setLayout(new SymbolLayout() {{
            setSymbolPlacement(SymbolPlacement.line);
            setSymbolSpacing(500);
            setTextField(new ToStringExpression(new Round(new Divide(Korkeus.millimeters(), 1000))));
            setTextFont(MmlFonts.LIBERATION_SANS);
            setTextSize(12);
            setTextMaxAngle(30);
        }});
        setPaint(new SymbolPaint() {{
            setTextColor(BROWN);
            setTextHaloColor(TerrainStyle.FOREST);
            setTextHaloWidth(2);
        }});
    }
}
