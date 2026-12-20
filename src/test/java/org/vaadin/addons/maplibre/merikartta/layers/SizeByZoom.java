package org.vaadin.addons.maplibre.merikartta.layers;

import org.vaadin.addons.maplibre.dto.expressions.Interpolate;

/**
 * Size (line width, text size, circle radius, icon scale) that grows exponentially (base 1.4)
 * with the zoom level between two zoom levels. Used by most of the nautical layers.
 */
public final class SizeByZoom {

    private static final double EXPONENT_BASE = 1.4;

    private SizeByZoom() {
    }

    public static Interpolate of(double zoom0, double size0, double zoom1, double size1) {
        return Interpolate.exponential(EXPONENT_BASE).zoomStops(zoom0, size0, zoom1, size1);
    }
}
