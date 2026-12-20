package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.NamedColor;
import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Get;

/**
 * Edges of fields, thin black lines.
 */
public class MaastokuvionReuna extends TerrainLineLayer {

    public MaastokuvionReuna() {
        super("mk-maastokuvionreuna", MmlSourceLayers.MAASTOALUEEN_REUNA, TerrainStyle.TERRAIN_ZOOM);
        setFilter(new All(new EqualTo(new Get("kohdeluokka"), Kohdeluokka.MAASTOKUVION_REUNA),
                Kohdeluokka.cartographicIn(Kohdeluokka.PELTO, Kohdeluokka.PUUTARHA, Kohdeluokka.NIITTY)));
        setPaint(new LinePaint() {{
            setLineColor(NamedColor.BLACK);
            setLineWidth(0.7);
        }});
    }
}
