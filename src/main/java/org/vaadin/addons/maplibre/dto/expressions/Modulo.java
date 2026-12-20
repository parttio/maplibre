package org.vaadin.addons.maplibre.dto.expressions;

/**
 * The remainder after integer division: {@code ["%", dividend, divisor]}, e.g. for picking
 * every n:th feature, like the contour lines that are multiples of 20 meters.
 */
public class Modulo extends FunctionExpression {
    public Modulo(Object dividend, Object divisor) {
        super("%", dividend, divisor);
    }
}
