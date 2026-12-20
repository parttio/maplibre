package org.vaadin.addons.maplibre;

import org.vaadin.addons.maplibre.dto.LayoutProperties;
import org.vaadin.addons.maplibre.dto.PaintProperties;

/**
 * A handle to a style layer of the map. Besides the layers added with the Java API, handles
 * to any layer of the style, including the layers of a style loaded from a URL, can be
 * obtained with {@link MapLibre#getLayer(String)}.
 */
public class Layer {
    final String id;
    final MapLibre map;

    public Layer(String id, MapLibre map) {
        this.id = id;
        this.map = map;
        map.registerLayer(id, this);
    }

    /**
     * Removes this layer, and its source if no other layer uses it.
     */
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

    /**
     * Applies every property that is set in the given paint DTO to this layer, e.g.
     * {@code layer.setPaint(new LinePaint(color, 2.0))}. The properties that are not set in the
     * DTO are left as they are.
     *
     * @param paint the paint properties, e.g. {@link LinePaint} or {@link FillPaint}
     */
    public void setPaint(PaintProperties paint) {
        map.setPaint(id, paint);
    }

    /**
     * Applies every property that is set in the given layout DTO to this layer, e.g.
     * {@code layer.setLayout(layout)} with a {@link LineLayout}. The properties that are not set in
     * the DTO are left as they are.
     *
     * @param layout the layout properties, e.g. {@link LineLayout} or
     *               {@link org.vaadin.addons.maplibre.dto.SymbolLayout}
     */
    public void setLayout(LayoutProperties layout) {
        map.setLayout(id, layout);
    }

    /**
     * Sets the zoom range in which this layer is shown, see {@link MapLibre#setLayerZoomRange}.
     *
     * @param minZoom the minimum zoom level (inclusive)
     * @param maxZoom the maximum zoom level (exclusive); use 24 for no limit
     */
    public void setZoomRange(double minZoom, double maxZoom) {
        map.setLayerZoomRange(id, minZoom, maxZoom);
    }

    /**
     * Sets the minimum zoom level from which this layer is shown ({@code minzoom}), keeping the
     * current maximum zoom level.
     *
     * @param minZoom the minimum zoom level (inclusive)
     */
    public void setMinZoom(double minZoom) {
        map.setLayerMinZoom(id, minZoom);
    }

    /**
     * Sets the maximum zoom level up to which this layer is shown ({@code maxzoom}), keeping the
     * current minimum zoom level.
     *
     * @param maxZoom the maximum zoom level (exclusive)
     */
    public void setMaxZoom(double maxZoom) {
        map.setLayerMaxZoom(id, maxZoom);
    }
}
