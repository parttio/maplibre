package org.vaadin.addons.maplibre.dto.expressions;

/**
 * The current zoom level: {@code ["zoom"]}. Can be used only as the input of a top level
 * {@link Step} or {@link Interpolate}.
 */
public class Zoom extends FunctionExpression {
    public Zoom() {
        super("zoom");
    }
}
