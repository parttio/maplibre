package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.LineLayout;
import org.vaadin.addons.maplibre.LinePaint;

/**
 * Fill (red) of a road class ({@link Tieluokka}), drawn with round caps and joins.
 */
public class TieTaytto extends TerrainLineLayer {

    public TieTaytto(Tieluokka luokka) {
        super("mk-tie" + luokka.getNumber() + "-taytto", MmlSourceLayers.LIIKENNE, TerrainStyle.TERRAIN_ZOOM);
        setFilter(luokka.filter());
        setLayout(new LineLayout() {{
            setLineCap(LineCap.round);
            setLineJoin(LineJoin.round);
        }});
        setPaint(new LinePaint() {{
            setLineColor(HexColor.of("#BB271A"));
            setLineWidth(luokka.fillWidth());
        }});
    }
}
