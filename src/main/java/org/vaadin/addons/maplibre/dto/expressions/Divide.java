package org.vaadin.addons.maplibre.dto.expressions;

/**
 * Division of two numbers: {@code ["/", dividend, divisor]}.
 */
public class Divide extends FunctionExpression {
    public Divide(Object dividend, Object divisor) {
        super("/", dividend, divisor);
    }
}
