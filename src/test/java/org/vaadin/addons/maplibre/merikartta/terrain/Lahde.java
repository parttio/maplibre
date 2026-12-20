package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.merikartta.layers.MeriSprite;

/**
 * Spring (lähde) symbol from the nautical sprite. The layer id has the sprite prefix like the
 * original.
 */
public class Lahde extends TerrainSymbolLayer {

    public Lahde() {
        super("meri:lahde", MmlSourceLayers.MAASTO_PISTE, 13);
        setFilter(Kohdeluokka.in(Kohdeluokka.LAHDE));
        setLayout(new SymbolLayout() {{
            setIconImage(MeriSprite.MERI + ":lahde");
            setIconAllowOverlap(true);
            setIconSize(Interpolate.linear().zoomStops(13, 1.1, 17, 2));
        }});
    }
}
