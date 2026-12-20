package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.expressions.Coalesce;
import org.vaadin.addons.maplibre.dto.expressions.Expression;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.GreaterThan;

/**
 * Selects the numbered roads. On zoom level 14 the road number property is missing from the
 * unnumbered roads, on the generalized zoom levels (up to 13) it is 0.
 */
public final class Numbered {

    private Numbered() {
    }

    /**
     * @return true for the roads that have a road number
     */
    public static Expression roads() {
        return new GreaterThan(new Coalesce(new Get("tienumero"), 0), 0);
    }
}
