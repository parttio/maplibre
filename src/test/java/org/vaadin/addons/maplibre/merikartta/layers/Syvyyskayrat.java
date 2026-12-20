package org.vaadin.addons.maplibre.merikartta.layers;

import org.vaadin.addons.maplibre.dto.expressions.Expression;
import org.vaadin.addons.maplibre.dto.expressions.InList;

import java.util.List;

/**
 * Depth contours (syvyyskäyrät) of the nautical chart: the standard depths and the zoom level
 * from which the auxiliary contours are shown.
 */
public final class Syvyyskayrat {

    private Syvyyskayrat() {
    }

    /**
     * The standard contour depths in meters of the nautical chart. Other depths (4-5, 7-9, 11-14
     * and 16-19 m) are auxiliary contours.
     */
    public static final List<Integer> PAAKAYRAT = List.of(2, 3, 6, 10, 15, 20, 30, 50, 100, 200);

    /** The zoom level from which the auxiliary contours are shown. */
    public static final int APUKAYRA_ZOOM = 14;

    /** Matches the features of the standard contours. */
    public static Expression onPaakayra() {
        return InList.property("syvyys", PAAKAYRAT);
    }
}
