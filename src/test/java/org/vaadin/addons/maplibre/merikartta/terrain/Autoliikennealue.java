package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.FillPaint;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.GeometryType;

/**
 * Areas for motor traffic (autoliikennealue), e.g. parking lots, in brown.
 */
public class Autoliikennealue extends TerrainFillLayer {

    public Autoliikennealue() {
        super("mk-autoliikennealue", MmlSourceLayers.LIIKENNE, TerrainStyle.TERRAIN_ZOOM);
        setFilter(new All(new EqualTo(new GeometryType(), "Polygon"), Kohdeluokka.in(Kohdeluokka.AUTOLIIKENNEALUE)));
        setPaint(new FillPaint(new RgbColor(203, 143, 101)));
    }
}
