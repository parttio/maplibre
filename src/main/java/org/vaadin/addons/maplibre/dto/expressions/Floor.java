package org.vaadin.addons.maplibre.dto.expressions;

/**
 * Rounds a number down to the nearest integer: {@code ["floor", number]}.
 */
public class Floor extends FunctionExpression {
    public Floor(Object number) {
        super("floor", number);
    }
}
