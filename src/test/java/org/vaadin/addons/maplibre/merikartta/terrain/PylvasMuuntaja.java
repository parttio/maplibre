package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.NamedColor;
import org.vaadin.addons.maplibre.dto.CirclePaint;

/**
 * Pylons and transformers (pylväs, muuntaja) of power lines as small white circles with a black
 * outline.
 */
public class PylvasMuuntaja extends TerrainCircleLayer {

    public PylvasMuuntaja() {
        super("mk-pylvas-muuntaja", MmlSourceLayers.RAKENNELMA, 14);
        setFilter(Kohdeluokka.in(Kohdeluokka.PYLVAS, Kohdeluokka.MUUNTAJA));
        setPaint(new CirclePaint() {{
            setCircleColor(NamedColor.WHITE);
            setCircleRadius(5);
            setCircleStrokeColor(NamedColor.BLACK);
            setCircleStrokeWidth(1);
        }});
    }
}
