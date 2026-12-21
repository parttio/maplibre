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

    /**
     * Like {@link #of(double, double, double, double)} from zoom level 12 on, but narrower on the zoom
     * levels 10-11 (the width multiplied by {@code factor} on zoom level 10): the roads are wide for the
     * close zoom levels, and on the small ones the towns would be hidden under them.
     */
    public static Interpolate narrow(double zoom0, double width0, double zoom1, double width1, double factor) {
        return Interpolate.exponential(EXPONENT_BASE).zoomStops(
                10, width(zoom0, width0, zoom1, width1, 10) * factor,
                12, width(zoom0, width0, zoom1, width1, 12),
                zoom1, width1);
    }

    /** @see #narrow(double, double, double, double, double) with the factor 0.45 */
    public static Interpolate narrow(double zoom0, double width0, double zoom1, double width1) {
        return narrow(zoom0, width0, zoom1, width1, 0.45);
    }

    /** The width on the given zoom level of the exponential interpolation between the two stops. */
    private static double width(double zoom0, double width0, double zoom1, double width1, double zoom) {
        return width0 + (width1 - width0) * (Math.pow(EXPONENT_BASE, zoom - zoom0) - 1)
                / (Math.pow(EXPONENT_BASE, zoom1 - zoom0) - 1);
    }
}
