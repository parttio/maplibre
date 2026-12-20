package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.expressions.Coalesce;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Expression;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Modulo;
import org.vaadin.addons.maplibre.dto.expressions.Multiply;

/**
 * The elevation of the contour lines ({@code korkeus} source layer) and the line selections made
 * from it.
 */
public final class Korkeus {

    /** The elevation difference of the main contours (johtokäyrä) in meters. */
    public static final int JOHTOKAYRA_INTERVAL_M = 20;

    private Korkeus() {
    }

    /**
     * Elevation in millimeters: on zoom level 14 the {@code korkeusarvo} property (every 2.5 m),
     * on the generalized zoom levels (up to 13) only {@code korkeus} in meters (every 10 m).
     *
     * @return the elevation expression
     */
    public static Expression millimeters() {
        return new Coalesce(new Get("korkeusarvo"),
                new Multiply(new Coalesce(new Get("korkeus"), 0), 1000));
    }

    /**
     * @return true for the main contours (johtokäyrä), drawn thicker and labeled like on MML's
     * raster map
     */
    public static Expression isJohtokayra() {
        return new EqualTo(new Modulo(millimeters(), JOHTOKAYRA_INTERVAL_M * 1000), 0);
    }

    /**
     * @param intervalMm the interval in millimeters
     * @param remainder  the remainder of the elevation divided by the interval
     * @return true for the contours whose elevation modulo the interval is the remainder
     */
    public static Expression moduloEquals(int intervalMm, int remainder) {
        return new EqualTo(new Modulo(millimeters(), intervalMm), remainder);
    }
}
