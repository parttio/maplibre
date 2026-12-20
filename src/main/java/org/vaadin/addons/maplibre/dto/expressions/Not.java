package org.vaadin.addons.maplibre.dto.expressions;

/**
 * Logical negation: {@code ["!", expression]}.
 */
public class Not extends FunctionExpression {
    public Not(Expression expression) {
        super("!", expression);
    }
}
