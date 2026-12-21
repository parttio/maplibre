package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.CircleLayerDefinition;

/**
 * Base class of the terrain circle layers: reads a source layer of the own topographic database tiles
 * ({@link MtkSource}, in the schema of MML's background map).
 */
public abstract class TerrainCircleLayer extends CircleLayerDefinition {

    /**
     * @param id          the id of the layer
     * @param sourceLayer the source layer of the background map, see {@link MmlSourceLayers}
     * @param minZoom     the zoom level from which the layer is shown
     */
    protected TerrainCircleLayer(String id, String sourceLayer, int minZoom) {
        super(id);
        setSource(MtkSource.ID);
        setSourceLayer(sourceLayer);
        setMinZoom(minZoom);
    }
}
