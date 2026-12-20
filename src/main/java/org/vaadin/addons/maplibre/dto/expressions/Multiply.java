package org.vaadin.addons.maplibre.dto.expressions;

/**
 * The product of the operands: {@code ["*", a, b, ...]}.
 */
public class Multiply extends FunctionExpression {
    public Multiply(Object... operands) {
        super("*", operands);
    }
}
