package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.NamedColor;
import org.vaadin.addons.maplibre.LineLayout;
import org.vaadin.addons.maplibre.LinePaint;

/**
 * Casing (black outline) of a road class ({@link Tieluokka}), drawn with round caps and joins.
 */
public class TieReuna extends TerrainLineLayer {

    public TieReuna(Tieluokka luokka) {
        this(luokka, false);
    }

    /**
     * @param luokka the road class
     * @param small  the variant for the zoom levels 10-11 of a class that has one
     *               ({@link Tieluokka#hasSmallVariant()}); the normal layer of such a class starts at zoom level 12
     */
    public TieReuna(Tieluokka luokka, boolean small) {
        super("mk-tie" + luokka.getNumber() + "-reuna" + (small ? "-pieni" : ""), MmlSourceLayers.LIIKENNE,
                luokka.hasSmallVariant() && !small ? Tieluokka.SMALL_VARIANT_MAX_ZOOM : TerrainStyle.TERRAIN_ZOOM);
        if (small) {
            setMaxZoom(Tieluokka.SMALL_VARIANT_MAX_ZOOM);
        }
        setFilter(small ? luokka.smallFilter() : luokka.filter());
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
