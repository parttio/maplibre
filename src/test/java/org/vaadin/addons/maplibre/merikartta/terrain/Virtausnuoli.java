package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.merikartta.layers.MeriSprite;

/**
 * Flow direction arrow (virtausnuoli) of streams, rotated to the direction of the feature.
 */
public class Virtausnuoli extends TerrainSymbolLayer {

    public Virtausnuoli() {
        super("mk-virtausnuoli", MmlSourceLayers.SYMBOLI, 14);
        setFilter(Kohdeluokka.in(Kohdeluokka.VIRTAUSNUOLI_36392, Kohdeluokka.VIRTAUSNUOLI_36393));
        setLayout(new SymbolLayout() {{
            setIconImage(MeriSprite.MERI + ":virtausnuoli");
            setIconRotationAlignment(TextRotationAlignment.map);
            setIconRotate(Suunta.clockwiseDegrees());
            setIconSize(Interpolate.linear().zoomStops(14, 1.3, 17, 2.2));
        }});
    }
}
