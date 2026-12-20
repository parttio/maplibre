package org.vaadin.addons.maplibre.dto.expressions;

/**
 * Rounds a number to the nearest integer, halves away from zero: {@code ["round", number]}.
 */
public class Round extends FunctionExpression {
    public Round(Object number) {
        super("round", number);
    }
}
