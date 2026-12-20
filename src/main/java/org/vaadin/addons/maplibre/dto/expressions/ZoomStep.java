package org.vaadin.addons.maplibre.dto.expressions;

import in.virit.color.Color;

/**
 * A zoom level and the value at that zoom level, a stop of a zoom based {@link Interpolate}.
 * The zoom level can be fractional.
 */
public class ZoomStep {
    private final double zoom;
    private final Object value;

    public ZoomStep(int zoom, String value) {
        this(zoom, (Object) value);
    }

    public ZoomStep(int zoom, double value) {
        this(zoom, (Object) value);
    }

    public ZoomStep(int zoom, int value) {
        this(zoom, (Object) value);
    }

    public ZoomStep(int zoom, Color value) {
        this(zoom, (Object) value);
    }

    public ZoomStep(int zoom, Expression expression) {
        this(zoom, (Object) expression);
    }

    public ZoomStep(double zoom, String value) {
        this(zoom, (Object) value);
    }

    public ZoomStep(double zoom, double value) {
        this(zoom, (Object) value);
    }

    public ZoomStep(double zoom, Color value) {
        this(zoom, (Object) value);
    }

    public ZoomStep(double zoom, Expression expression) {
        this(zoom, (Object) expression);
    }

    private ZoomStep(double zoom, Object value) {
        this.zoom = zoom;
        this.value = value;
    }

    /**
     * @return the zoom level, truncated to an integer; see {@link #getZoomLevel()} for fractional levels
     */
    public int getZoom() {
        return (int) zoom;
    }

    /**
     * @return the exact zoom level
     */
    public double getZoomLevel() {
        return zoom;
    }

    public Object getValue() {
        return value;
    }
}
