package org.vaadin.addons.maplibre.merikartta.layers;

import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Get;

/**
 * Cairn (kummeli) with the topographic map symbol.
 */
public class TurvalaiteKummeli extends MeriSourceSymbolLayer {

    public TurvalaiteKummeli() {
        super("turvalaite-kummeli", Turvalaite.SOURCE_LAYER, 11);
        setFilter(new EqualTo(new Get("symboli"), Turvalaitesymbolit.KUMMELI));
        setLayout(new SymbolLayout() {{
            setIconImage(MeriSprite.TOPO + ":SKum");
            setIconSize(0.25);
            setIconAllowOverlap(true);
        }});
    }
}
