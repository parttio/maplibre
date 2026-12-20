package org.vaadin.addons.maplibre;

public class Layer {
    final String id;
    final MapLibre map;

    public Layer(String id, MapLibre map) {
        this.id = id;
        this.map = map;
        map.registerLayer(id, this);
    }

    public void remove() {
        map.removeLayer(this);
    }

    /** Shows or hides this layer. */
    public void setVisible(boolean visible) {
        map.setLayerVisible(id, visible);
    }

    /** Sets a paint property of this layer, see {@link MapLibre#setPaintProperty}. */
    public void setPaintProperty(String name, Object value) {
        map.setPaintProperty(id, name, value);
    }

    /** Sets a layout property of this layer, see {@link MapLibre#setLayoutProperty}. */
    public void setLayoutProperty(String name, Object value) {
        map.setLayoutProperty(id, name, value);
    }
}
