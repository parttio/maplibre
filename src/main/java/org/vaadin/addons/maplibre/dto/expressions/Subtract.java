package org.vaadin.addons.maplibre.dto.expressions;

/**
 * Subtraction {@code ["-", minuend, subtrahend]}, or the negation of a single operand
 * {@code ["-", operand]}.
 */
public class Subtract extends FunctionExpression {
    public Subtract(Object minuend, Object subtrahend) {
        super("-", minuend, subtrahend);
    }

    /**
     * @param operand the number to negate
     */
    public Subtract(Object operand) {
        super("-", operand);
    }
}
