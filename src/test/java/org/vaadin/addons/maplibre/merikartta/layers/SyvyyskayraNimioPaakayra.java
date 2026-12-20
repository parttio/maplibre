package org.vaadin.addons.maplibre.merikartta.layers;

/**
 * Labels of the standard depth contours.
 */
public class SyvyyskayraNimioPaakayra extends SyvyyskayraNimio {
    public SyvyyskayraNimioPaakayra() {
        super("syvyyskayra-nimio", 12, Syvyyskayrat.onPaakayra());
    }
}
