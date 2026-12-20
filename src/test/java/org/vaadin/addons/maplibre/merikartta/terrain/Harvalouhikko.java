package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.expressions.Coalesce;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.dto.expressions.Modulo;
import org.vaadin.addons.maplibre.dto.expressions.Multiply;
import org.vaadin.addons.maplibre.merikartta.layers.MeriSprite;

/**
 * Sparse stony ground (harvalouhikko) as small black triangles. The direction of each triangle
 * varies (one of four, by the id of the feature) like on MML's raster map.
 */
public class Harvalouhikko extends TerrainSymbolLayer {

    public Harvalouhikko() {
        super("mk-harvalouhikko", MmlSourceLayers.MAASTO_PISTE, 13);
        setFilter(Kohdeluokka.in(Kohdeluokka.HARVALOUHIKKO));
        setLayout(new SymbolLayout() {{
            setIconImage(MeriSprite.MERI + ":harvalouhikko");
            setIconAllowOverlap(true);
            setIconRotate(new Multiply(new Modulo(new Coalesce(new Get("mtk_id"), 0), 4), 90));
            setIconSize(Interpolate.linear().zoomStops(13, 0.7, 17, 1.8));
        }});
    }
}
