package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.FillPaint;
import org.vaadin.addons.maplibre.dto.expressions.CaseExpression;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.When;

/**
 * Open marsh (avosuo): green when hard to cross, yellowish olive when easy to cross.
 */
public class Avosuo extends KohdeluokkaAlue {

    /**
     * @param sourceLayer one of {@link KohdeluokkaAlue#SOURCE_LAYERS}
     */
    public Avosuo(String sourceLayer) {
        super("avosuo", sourceLayer, Kohdeluokka.SUO_HELPPOKULKUINEN_PUUTON, Kohdeluokka.SUO_VAIKEAKULKUINEN_PUUTON);
        setPaint(new FillPaint() {{
            setFillColor(new CaseExpression(HexColor.of("#D1CC41"),
                    new When(new EqualTo(new Get("kohdeluokka"), Kohdeluokka.SUO_VAIKEAKULKUINEN_PUUTON),
                            HexColor.of("#A9D785"))));
        }});
    }
}
