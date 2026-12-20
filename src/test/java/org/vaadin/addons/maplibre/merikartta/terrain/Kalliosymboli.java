package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.dto.CirclePaint;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;

/**
 * A rock outcrop as a point (the old MTK rock symbol, feature class as in the rock area): a gray
 * circle that grows with the zoom level.
 */
public class Kalliosymboli extends TerrainCircleLayer {

    public Kalliosymboli() {
        super("mk-kalliosymboli", MmlSourceLayers.MAASTO_PISTE, 13);
        setFilter(Kohdeluokka.in(Kohdeluokka.KALLIO));
        setPaint(new CirclePaint() {{
            setCircleColor(HexColor.of("#c6c6c6"));
            setCircleRadius(Interpolate.linear().zoomStops(13, 1, 25, 30));
        }});
    }
}
