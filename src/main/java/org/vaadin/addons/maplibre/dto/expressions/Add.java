package org.vaadin.addons.maplibre.dto.expressions;

/**
 * The sum of the operands: {@code ["+", a, b, ...]}.
 */
public class Add extends FunctionExpression {
    public Add(Object... operands) {
        super("+", operands);
    }
}
