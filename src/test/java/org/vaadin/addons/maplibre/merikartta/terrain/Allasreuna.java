package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.LinePaint;

/**
 * The edge of basins (altaat) in blue.
 */
public class Allasreuna extends TerrainLineLayer {

    public Allasreuna() {
        super("mk-allasreuna", MmlSourceLayers.VESISTO_ALUE, TerrainStyle.TERRAIN_ZOOM);
        setFilter(Kohdeluokka.in(Kohdeluokka.ALLAS));
        setPaint(new LinePaint() {{
            setLineColor(HexColor.of("#3C98CA"));
        }});
    }
}
