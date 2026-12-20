package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.expressions.CaseExpression;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.When;

/**
 * Narrow streams in blue, the wider class (36312) twice as thick.
 */
public class Virtavesikapea extends TerrainLineLayer {

    public Virtavesikapea() {
        super("mk-virtavesikapea", MmlSourceLayers.VESISTO_VIIVA, TerrainStyle.TERRAIN_ZOOM);
        setFilter(Kohdeluokka.in(Kohdeluokka.VIRTAVESI_KAPEA_36311, Kohdeluokka.VIRTAVESI_KAPEA_36312));
        setPaint(new LinePaint() {{
            setLineColor(HexColor.of("#0099FF"));
            setLineWidth(new CaseExpression(1,
                    new When(new EqualTo(new Get("kohdeluokka"), Kohdeluokka.VIRTAVESI_KAPEA_36312), 2)));
        }});
    }
}
