package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.NamedColor;
import org.vaadin.addons.maplibre.LinePaint;

/**
 * Piers (pistolaituri) as a black line.
 */
public class Pistolaituri extends TerrainLineLayer {

    public Pistolaituri() {
        super("mk-pistolaituri", MmlSourceLayers.RAKENNELMA, 13);
        setFilter(Kohdeluokka.in(Kohdeluokka.PISTOLAITURI_45111, Kohdeluokka.PISTOLAITURI_45112));
        setPaint(new LinePaint() {{
            setLineColor(NamedColor.BLACK);
            setLineWidth(RoadWidth.of(6, 0.7, 20, 20));
        }});
    }
}
