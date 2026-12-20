package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.NamedColor;
import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;

/**
 * Edges of special areas (airports, sports areas...) in black, thickening with the zoom level.
 */
public class ErityisalueenReuna extends TerrainLineLayer {

    public ErityisalueenReuna() {
        super("mk-erityisalueenreuna", MmlSourceLayers.MAASTOALUEEN_REUNA, TerrainStyle.TERRAIN_ZOOM);
        setFilter(Kohdeluokka.cartographicIn(Kohdeluokka.ERITYISALUE_32200, Kohdeluokka.ERITYISALUE_32300,
                Kohdeluokka.LENTOKENTTA_32411, Kohdeluokka.LENTOKENTTA_32412, Kohdeluokka.LENTOKENTTA_32413,
                Kohdeluokka.LENTOKENTTA_32414, Kohdeluokka.LENTOKENTTA_32415, Kohdeluokka.LENTOKENTTA_32416,
                Kohdeluokka.LENTOKENTTA_32417, Kohdeluokka.LENTOKENTTA_32418,
                Kohdeluokka.URHEILU_JA_VIRKISTYSALUE));
        setPaint(new LinePaint() {{
            setLineColor(NamedColor.BLACK);
            setLineWidth(Interpolate.linear().zoomStops(10, 0.05, 16, 2.0));
        }});
    }
}
