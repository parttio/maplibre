package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.LineLayout;
import org.vaadin.addons.maplibre.LinePaint;

/**
 * Fill (red) of a road class ({@link Tieluokka}), drawn with round caps and joins.
 */
public class TieTaytto extends TerrainLineLayer {

    public TieTaytto(Tieluokka luokka) {
        this(luokka, false);
    }

    /**
     * @param luokka the road class
     * @param small  the variant for the zoom levels 10-11 of a class that has one
     *               ({@link Tieluokka#hasSmallVariant()}); the normal layer of such a class starts at zoom level 12
     */
    public TieTaytto(Tieluokka luokka, boolean small) {
        super("mk-tie" + luokka.getNumber() + "-taytto" + (small ? "-pieni" : ""), MmlSourceLayers.LIIKENNE,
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
            setLineColor(HexColor.of("#BB271A"));
            setLineWidth(luokka.fillWidth());
        }});
    }
}
