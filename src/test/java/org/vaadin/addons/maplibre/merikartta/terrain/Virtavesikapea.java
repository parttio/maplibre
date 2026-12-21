package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.expressions.CaseExpression;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.When;

/**
 * Narrow streams in blue, the wider class (36312) twice as thick. On the generalized zoom levels
 * 12-13 MML leaves out narrow river areas and gives only their centerline (36314), drawn like the
 * wider streams; without it rivers that connect lakes would be cut.
 */
public class Virtavesikapea extends TerrainLineLayer {

    public Virtavesikapea() {
        super("mk-virtavesikapea", MmlSourceLayers.VESISTO_VIIVA, TerrainStyle.TERRAIN_ZOOM);
        setFilter(Kohdeluokka.in(Kohdeluokka.VIRTAVESI_KAPEA_36311, Kohdeluokka.VIRTAVESI_KAPEA_36312,
                Kohdeluokka.VIRTAVESI_KESKIVIIVA_36314));
        setPaint(new LinePaint() {{
            setLineColor(HexColor.of("#0099FF"));
            setLineWidth(new CaseExpression(1,
                    new When(new EqualTo(new Get("kohdeluokka"), Kohdeluokka.VIRTAVESI_KAPEA_36312), 2),
                    new When(new EqualTo(new Get("kohdeluokka"), Kohdeluokka.VIRTAVESI_KESKIVIIVA_36314), 2)));
        }});
    }
}
