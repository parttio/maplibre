package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.dto.expressions.Match;
import org.vaadin.addons.maplibre.merikartta.layers.MeriSprite;

/**
 * Vegetation of forest land: the symbol of a conifer, deciduous tree, mixed tree or bush. The
 * symbols are in the nautical sprite.
 */
public class MetsamaanKasvillisuus extends TerrainSymbolLayer {

    public MetsamaanKasvillisuus() {
        super("mk-metsamaankasvillisuus", MmlSourceLayers.SYMBOLI, 14);
        setFilter(Kohdeluokka.in(Kohdeluokka.KASVILLISUUS_HAVUPUU, Kohdeluokka.KASVILLISUUS_LEHTIPUU,
                Kohdeluokka.KASVILLISUUS_SEKAPUU, Kohdeluokka.KASVILLISUUS_PENSAIKKO));
        setLayout(new SymbolLayout() {{
            setIconImage(new Match(new Get("kohdeluokka"))
                    .when(Kohdeluokka.KASVILLISUUS_LEHTIPUU, MeriSprite.MERI + ":lehtipuu")
                    .when(Kohdeluokka.KASVILLISUUS_SEKAPUU, MeriSprite.MERI + ":sekapuu")
                    .when(Kohdeluokka.KASVILLISUUS_PENSAIKKO, MeriSprite.MERI + ":pensaikko")
                    .otherwise(MeriSprite.MERI + ":havupuu"));
            setIconSize(Interpolate.linear().zoomStops(14, 1.3, 17, 2.2));
        }});
    }
}
