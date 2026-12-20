package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.expressions.Interpolate;

/**
 * Width of the roads and paths: grows exponentially (base 1.55) with the zoom level between two
 * zoom levels.
 */
public final class RoadWidth {

    private static final double EXPONENT_BASE = 1.55;

    private RoadWidth() {
    }

    public static Interpolate of(double zoom0, double width0, double zoom1, double width1) {
        return Interpolate.exponential(EXPONENT_BASE).zoomStops(zoom0, width0, zoom1, width1);
    }
}
