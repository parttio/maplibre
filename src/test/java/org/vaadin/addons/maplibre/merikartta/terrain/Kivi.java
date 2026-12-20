package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.merikartta.layers.MmlFonts;

/**
 * Boulder (kivi) as a {@code T} turned upside down.
 */
public class Kivi extends TerrainSymbolLayer {

    public Kivi() {
        super("mk-kivi", MmlSourceLayers.MAASTO_PISTE, 13);
        setFilter(Kohdeluokka.in(Kohdeluokka.KIVI));
        setLayout(new SymbolLayout() {{
            setTextField("T");
            setTextFont(MmlFonts.LIBERATION_SANS);
            setTextRotate(180);
            setTextAllowOverlap(true);
        }});
    }
}
