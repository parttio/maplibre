package org.vaadin.addons.maplibre.merikartta.layers;

import in.virit.color.Color;
import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.MapLibre;
import org.vaadin.addons.maplibre.dto.expressions.Expression;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.dto.expressions.ZoomStep;

/**
 * Tweaks the water layers of MML's base map to the coloring of the nautical chart: the water is
 * dark blue on small zooms and turns turquoise on close zooms, and the shoreline is blue and
 * visible from zoom level 10.
 */
public class WaterColoring {

    private static final Color SHORE = HexColor.of("#3C98CA");

    private static final int SHORE_MIN_ZOOM = 10;

    private static final int MAX_ZOOM = 24;

    public static Expression waterFill() {
        return Interpolate.linear().zoom(
                new ZoomStep(6, HexColor.of("#023E9C")),
                new ZoomStep(11, HexColor.of("#80FFFE")));
    }

    public static Expression shoreWidth() {
        return Interpolate.linear().zoom(new ZoomStep(SHORE_MIN_ZOOM, 0.6), new ZoomStep(16, 3.0));
    }

    public void applyTo(MapLibre map) {
        map.setPaintProperty(MmlBaseMapLayers.WATER, "fill-color", waterFill());
        map.setLayerZoomRange(MmlBaseMapLayers.WATER_EDGE, SHORE_MIN_ZOOM, MAX_ZOOM);
        map.setPaintProperty(MmlBaseMapLayers.WATER_EDGE, "line-color", SHORE);
        map.setPaintProperty(MmlBaseMapLayers.WATER_EDGE, "line-width", shoreWidth());
    }
}
