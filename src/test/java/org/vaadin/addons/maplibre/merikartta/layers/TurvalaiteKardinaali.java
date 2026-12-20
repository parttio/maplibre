package org.vaadin.addons.maplibre.merikartta.layers;

import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.expressions.InList;

import java.util.List;

/**
 * Base class of the cardinal mark layers. Each cardinal direction has its own icon.
 */
public abstract class TurvalaiteKardinaali extends MeriSourceSymbolLayer {

    /**
     * @param ilmansuunta the direction in the layer id and icon name, e.g. "pohjoinen"
     * @param symbolit    the {@code symboli} codes of the marks of this direction
     */
    protected TurvalaiteKardinaali(String ilmansuunta, List<String> symbolit) {
        super("turvalaite-kardinaali-" + ilmansuunta, Turvalaite.SOURCE_LAYER, 12);
        setFilter(InList.property("symboli", symbolit));
        setLayout(new SymbolLayout() {{
            setIconImage(MeriSprite.MERI + ":kardinaali_" + ilmansuunta);
            setIconSize(0.75);
            setIconAllowOverlap(true);
        }});
    }
}
