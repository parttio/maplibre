package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.LineLayerDefinition;
import org.vaadin.addons.maplibre.merikartta.layers.MmlBaseMapLayers;

/**
 * Base class of the terrain line layers: reads a source layer of MML's background map
 * ({@code taustakartta} source).
 */
public abstract class TerrainLineLayer extends LineLayerDefinition {

    /**
     * @param id          the id of the layer
     * @param sourceLayer the source layer of the background map, see {@link MmlSourceLayers}
     * @param minZoom     the zoom level from which the layer is shown
     */
    protected TerrainLineLayer(String id, String sourceLayer, int minZoom) {
        super(id);
        setSource(MmlBaseMapLayers.SOURCE);
        setSourceLayer(sourceLayer);
        setMinZoom(minZoom);
    }
}
