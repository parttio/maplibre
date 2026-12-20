package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.FillPaint;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Match;

/**
 * Agricultural land: fields (orange-yellow), gardens (green) and meadows (yellow).
 */
public class Maatalousmaa extends KohdeluokkaAlue {

    /**
     * @param sourceLayer one of {@link KohdeluokkaAlue#SOURCE_LAYERS}
     */
    public Maatalousmaa(String sourceLayer) {
        super("maatalousmaa", sourceLayer, Kohdeluokka.PELTO, Kohdeluokka.PUUTARHA, Kohdeluokka.NIITTY);
        setPaint(new FillPaint() {{
            setFillColor(new Match(new Get("kohdeluokka"))
                    .when(Kohdeluokka.PUUTARHA, HexColor.of("#bbd897"))
                    .when(Kohdeluokka.NIITTY, HexColor.of("#FDF27C"))
                    .otherwise(HexColor.of("#FFD980")));
        }});
    }
}
