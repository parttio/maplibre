package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.FillLayerDefinition;
import org.vaadin.addons.maplibre.merikartta.layers.MmlBaseMapLayers;

/**
 * Base class of the terrain fill layers: reads a source layer of MML's background map
 * ({@code taustakartta} source).
 */
public abstract class TerrainFillLayer extends FillLayerDefinition {

    /**
     * @param id          the id of the layer
     * @param sourceLayer the source layer of the background map, see {@link MmlSourceLayers}
     * @param minZoom     the zoom level from which the layer is shown
     */
    protected TerrainFillLayer(String id, String sourceLayer, int minZoom) {
        super(id);
        setSource(MmlBaseMapLayers.SOURCE);
        setSourceLayer(sourceLayer);
        setMinZoom(minZoom);
    }
}
