package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;

/**
 * Power lines (sähkölinja) as a thin dark gray line.
 */
public class Sahkolinja extends TerrainLineLayer {

    public Sahkolinja() {
        super("mk-sahkolinja", MmlSourceLayers.RAKENNELMA, 13);
        setFilter(Kohdeluokka.in(Kohdeluokka.SAHKOLINJA_22311, Kohdeluokka.SAHKOLINJA_22312));
        setPaint(new LinePaint() {{
            setLineColor(HexColor.of("#333333"));
            setLineWidth(Interpolate.linear().zoomStops(13, 0.75, 17, 1.8));
        }});
    }
}
