package org.vaadin.addons.maplibre.merikartta.layers;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.SymbolPaint;
import org.vaadin.addons.maplibre.dto.expressions.CaseExpression;
import org.vaadin.addons.maplibre.dto.expressions.Concat;
import org.vaadin.addons.maplibre.dto.expressions.Expression;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Has;
import org.vaadin.addons.maplibre.dto.expressions.Step;
import org.vaadin.addons.maplibre.dto.expressions.ToStringExpression;
import org.vaadin.addons.maplibre.dto.expressions.When;

/**
 * The speed limit as a label, e.g. "10 km/h". Closer in, the label also tells if causing waves
 * is prohibited ("aallokkokielto").
 */
public class NopeusrajoitusNimio extends MeriSourceSymbolLayer {

    private static final int AALLOKKOKIELTO_ZOOM = 14;

    public NopeusrajoitusNimio() {
        super(Nopeusrajoitus.ID_PREFIX + "-nimio", Nopeusrajoitus.SOURCE_LAYER, 12);
        setFilter(new Has("nopeus"));
        setLayout(new SymbolLayout() {{
            setTextField(teksti());
            setTextFont(MmlFonts.LIBERATION_SANS);
            setTextSize(SizeByZoom.of(12, 10, 16, 13));
        }});
        setPaint(new SymbolPaint() {{
            setTextColor(new RgbColor(120, 60, 170));
            setTextHaloColor(new RgbColor(255, 255, 255, 0.85));
            setTextHaloWidth(1.5);
        }});
    }

    private static Expression teksti() {
        return Step.zoom(nopeusTekstina(""))
                .from(AALLOKKOKIELTO_ZOOM, new CaseExpression(nopeusTekstina(""),
                        new When(new Get("aallokkokielto"), nopeusTekstina("\naallokkokielto"))));
    }

    private static Expression nopeusTekstina(String suffix) {
        return new Concat(new ToStringExpression(new Get("nopeus")), " km/h" + suffix);
    }
}
