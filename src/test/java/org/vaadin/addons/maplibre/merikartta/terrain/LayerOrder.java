package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.StyleLayerInfo;
import java.util.List;

/**
 * Finds positions in the layer order of a style, to insert new layers "after" an existing
 * layer, i.e. below the layer that follows it.
 */
final class LayerOrder {

    private LayerOrder() {
    }

    /**
     * @param layers the layers of the style in drawing order
     * @param id     the id of a layer
     * @return the id of the layer that is drawn right after (above) the given layer, or
     * {@code null} if there is none or the layer does not exist, which can be used as the
     * "before" layer for adding new layers on top of everything
     */
    static String idAfter(List<StyleLayerInfo> layers, String id) {
        for (int i = 0; i < layers.size() - 1; i++) {
            if (layers.get(i).id().equals(id)) {
                return layers.get(i + 1).id();
            }
        }
        return null;
    }
}
