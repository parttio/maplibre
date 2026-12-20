package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.NamedColor;
import org.vaadin.addons.maplibre.LineLayout;
import org.vaadin.addons.maplibre.LinePaint;

/**
 * Casing (black outline) of a road class ({@link Tieluokka}), drawn with round caps and joins.
 */
public class TieReuna extends TerrainLineLayer {

    public TieReuna(Tieluokka luokka) {
        super("mk-tie" + luokka.getNumber() + "-reuna", MmlSourceLayers.LIIKENNE, TerrainStyle.TERRAIN_ZOOM);
        setFilter(luokka.filter());
        setLayout(new LineLayout() {{
            setLineCap(LineCap.round);
            setLineJoin(LineJoin.round);
        }});
        setPaint(new LinePaint() {{
            setLineColor(NamedColor.BLACK);
            setLineWidth(luokka.casingWidth());
        }});
    }
}
