package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.merikartta.layers.MmlFonts;

/**
 * Map symbol of a meadow: the text {@code II}.
 */
public class Karttasymboli extends TerrainSymbolLayer {

    public Karttasymboli() {
        super("mk-karttasymboli", MmlSourceLayers.SYMBOLI, 14);
        setFilter(Kohdeluokka.in(Kohdeluokka.KARTTASYMBOLI_NIITTY));
        setLayout(new SymbolLayout() {{
            setTextField("II");
            setTextFont(MmlFonts.LIBERATION_SANS);
            setTextSize(11);
        }});
    }
}
