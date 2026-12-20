package org.vaadin.addons.maplibre.merikartta.layers;

import org.vaadin.addons.maplibre.dto.CircleLayerDefinition;

/**
 * Base class of the nautical circle layers: reads a source layer of the {@link MeriSource}.
 */
public abstract class MeriSourceCircleLayer extends CircleLayerDefinition {

    /**
     * @param id          the id of the layer
     * @param sourceLayer the source layer in {@code meri.pmtiles}
     * @param minZoom     the zoom level from which the layer is shown
     */
    protected MeriSourceCircleLayer(String id, String sourceLayer, int minZoom) {
        super(id);
        setSource(MeriSource.ID);
        setSourceLayer(sourceLayer);
        setMinZoom(minZoom);
    }
}
