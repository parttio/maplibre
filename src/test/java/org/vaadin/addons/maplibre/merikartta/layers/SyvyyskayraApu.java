package org.vaadin.addons.maplibre.merikartta.layers;

import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.expressions.Not;

/**
 * The auxiliary depth contours: dashed, and only on close zoom levels.
 */
public class SyvyyskayraApu extends MeriSourceLineLayer {

    public SyvyyskayraApu() {
        super("syvyyskayra-apu", "syvyyskayra", Syvyyskayrat.APUKAYRA_ZOOM);
        setFilter(new Not(Syvyyskayrat.onPaakayra()));
        setPaint(new LinePaint(Syvyyskayra.VARI, 1.0) {{
            setLineDasharray(4, 3);
        }});
    }
}
