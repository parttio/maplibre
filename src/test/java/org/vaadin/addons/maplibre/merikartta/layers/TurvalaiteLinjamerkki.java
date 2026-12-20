package org.vaadin.addons.maplibre.merikartta.layers;

import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.expressions.CaseExpression;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.When;

/**
 * Leading mark (linjamerkki): a board with a vertical bar. A lit one (a leading light) also has
 * a magenta light symbol (INT 1).
 */
public class TurvalaiteLinjamerkki extends MeriSourceSymbolLayer {

    private static final String VALAISTU = "K";

    public TurvalaiteLinjamerkki() {
        super("turvalaite-linjamerkki", Turvalaite.SOURCE_LAYER, 12);
        setFilter(new EqualTo(new Get("symboli"), Turvalaitesymbolit.LINJAMERKKI));
        setLayout(new SymbolLayout() {{
            setIconImage(new CaseExpression(MeriSprite.MERI + ":linjamerkki",
                    new When(new EqualTo(new Get("valaistu"), VALAISTU), MeriSprite.MERI + ":linjamerkki_valo")));
            setIconSize(SizeByZoom.of(12, 0.6, 16, 1));
            setIconAllowOverlap(true);
        }});
    }
}
