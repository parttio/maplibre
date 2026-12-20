package org.vaadin.addons.maplibre.merikartta.layers;

import in.virit.color.Color;
import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.FillPaint;
import org.vaadin.addons.maplibre.Layer;
import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.MapLibre;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.dto.expressions.Expression;

/**
 * Tweaks the water layers of MML's base map to the coloring of the nautical chart: the water is
 * dark blue on small zooms and turns turquoise on close zooms, and the shoreline is blue and
 * visible from zoom level 10.
 */
public class WaterColoring {

    private static final Color SHORE = HexColor.of("#3C98CA");

    private static final int SHORE_MIN_ZOOM = 10;

    public static Expression waterFill() {
        return Interpolate.linear().zoomStops(
                6, HexColor.of("#023E9C"),
                11, HexColor.of("#80FFFE"));
    }

    public static Expression shoreWidth() {
        return Interpolate.linear().zoomStops(SHORE_MIN_ZOOM, 0.6, 16, 3.0);
    }

    public static FillPaint waterPaint() {
        FillPaint paint = new FillPaint();
        paint.setFillColor(waterFill());
        return paint;
    }

    public static LinePaint shorePaint() {
        LinePaint paint = new LinePaint();
        paint.setLineColor(SHORE);
        paint.setLineWidth(shoreWidth());
        return paint;
    }

    public void applyTo(MapLibre map) {
        map.getLayer(MmlBaseMapLayers.WATER).setPaint(waterPaint());
        Layer shore = map.getLayer(MmlBaseMapLayers.WATER_EDGE);
        shore.setPaint(shorePaint());
        shore.setMinZoom(SHORE_MIN_ZOOM);
    }
}
