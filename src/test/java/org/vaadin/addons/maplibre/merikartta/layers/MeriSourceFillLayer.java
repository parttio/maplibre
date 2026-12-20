package org.vaadin.addons.maplibre.merikartta.layers;

import org.vaadin.addons.maplibre.dto.FillLayerDefinition;

/**
 * Base class of the nautical fill layers: reads a source layer of the {@link MeriSource}.
 */
public abstract class MeriSourceFillLayer extends FillLayerDefinition {

    /**
     * @param id          the id of the layer
     * @param sourceLayer the source layer in {@code meri.pmtiles}
     * @param minZoom     the zoom level from which the layer is shown
     */
    protected MeriSourceFillLayer(String id, String sourceLayer, int minZoom) {
        super(id);
        setSource(MeriSource.ID);
        setSourceLayer(sourceLayer);
        setMinZoom(minZoom);
    }
}
