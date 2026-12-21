package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.FillLayerDefinition;

/**
 * Base class of the terrain fill layers: reads a source layer of the own topographic database tiles
 * ({@link MtkSource}, in the schema of MML's background map).
 */
public abstract class TerrainFillLayer extends FillLayerDefinition {

    /**
     * @param id          the id of the layer
     * @param sourceLayer the source layer of the background map, see {@link MmlSourceLayers}
     * @param minZoom     the zoom level from which the layer is shown
     */
    protected TerrainFillLayer(String id, String sourceLayer, int minZoom) {
        super(id);
        setSource(MtkSource.ID);
        setSourceLayer(sourceLayer);
        setMinZoom(minZoom);
    }
}
