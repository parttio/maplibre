package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Get;

/**
 * An unclear shoreline as a dashed blue line.
 */
public class VedenReunaEpaselva extends TerrainLineLayer {

    public VedenReunaEpaselva() {
        super("mk-veden-reuna-epaselva", MmlSourceLayers.MAASTOALUEEN_REUNA, TerrainStyle.TERRAIN_ZOOM);
        setFilter(new All(new EqualTo(new Get("kohdeluokka"), Kohdeluokka.MAASTOKUVION_REUNA_EPASELVA),
                Kohdeluokka.cartographicIn(Kohdeluokka.VESIALUE_REUNA_36211, Kohdeluokka.VESIALUE_REUNA_36200,
                        Kohdeluokka.VESIALUE_REUNA_36313)));
        setPaint(new LinePaint() {{
            setLineColor(HexColor.of("#3C98CA"));
            setLineDasharray(2, 2);
        }});
    }
}
