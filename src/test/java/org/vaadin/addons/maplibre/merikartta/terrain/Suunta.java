package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.expressions.Coalesce;
import org.vaadin.addons.maplibre.dto.expressions.Expression;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Multiply;

/**
 * The direction ({@code suunta} property) of the point symbols of MML's background map: in
 * 1/10000 radians counterclockwise from east.
 */
public final class Suunta {

    private Suunta() {
    }

    /**
     * @return the direction as degrees clockwise (the {@code icon-rotate} and {@code text-rotate}
     * convention), 0 for features without a direction
     */
    public static Expression clockwiseDegrees() {
        return new Multiply(new Coalesce(new Get("suunta"), 0), -180 / (Math.PI * 10000));
    }
}
