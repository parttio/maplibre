package org.vaadin.addons.maplibre.merikartta.layers;

import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.dto.expressions.ZoomStep;

/**
 * Size (line width, text size, circle radius, icon scale) that grows exponentially (base 1.4)
 * with the zoom level between two zoom levels. Used by most of the nautical layers.
 */
public final class SizeByZoom {

    private static final double EXPONENT_BASE = 1.4;

    private SizeByZoom() {
    }

    public static Interpolate of(int zoom0, double size0, int zoom1, double size1) {
        return Interpolate.exponential(EXPONENT_BASE).zoom(new ZoomStep(zoom0, size0), new ZoomStep(zoom1, size1));
    }
}
