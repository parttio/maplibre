package org.vaadin.addons.maplibre.merikartta.layers;

import org.vaadin.addons.maplibre.dto.SymbolLayerDefinition;
import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.dto.expressions.ZoomStep;

/**
 * Base class of the rock symbols. The rocks come from the {@code maasto_piste} layer of MML's
 * base map ({@code taustakartta} source) with the old MTK feature class codes; they are not
 * part of the nautical data.
 */
public abstract class Vesikivi extends SymbolLayerDefinition {

    /**
     * @param kohdeluokka MTK feature class code of the rock type
     * @param icon        the icon in the {@link MeriSprite#MERI} sprite
     * @param rotation    rotation of the icon in degrees
     */
    protected Vesikivi(int kohdeluokka, String icon, int rotation) {
        super("vesikivi-" + kohdeluokka);
        setSource(MmlBaseMapLayers.SOURCE);
        setSourceLayer("maasto_piste");
        setMinZoom(12);
        setFilter(new EqualTo(new Get("kohdeluokka"), kohdeluokka));
        setLayout(new SymbolLayout() {{
            setIconImage(MeriSprite.MERI + ":" + icon);
            setIconSize(Interpolate.linear().zoom(new ZoomStep(12, 0.11), new ZoomStep(15, 0.2), new ZoomStep(17, 0.35)));
            setIconRotate(rotation);
            setIconAllowOverlap(true);
        }});
    }
}
