package org.vaadin.addons.maplibre.merikartta.layers;

import org.vaadin.addons.maplibre.dto.expressions.Not;

/**
 * Labels of the auxiliary depth contours, only on close zoom levels.
 */
public class SyvyyskayraNimioApu extends SyvyyskayraNimio {
    public SyvyyskayraNimioApu() {
        super("syvyyskayra-nimio-apu", Syvyyskayrat.APUKAYRA_ZOOM, new Not(Syvyyskayrat.onPaakayra()));
    }
}
