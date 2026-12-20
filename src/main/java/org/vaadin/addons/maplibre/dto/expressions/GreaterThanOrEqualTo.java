package org.vaadin.addons.maplibre.dto.expressions;

/**
 * Greater than or equal to comparison in the modern expression syntax: {@code [">=", left, right]}. Unlike the legacy
 * filter classes ({@link Equals}, {@link NotEquals}), both operands are expressions or plain
 * values, e.g. {@code new GreaterThanOrEqualTo(new Get("depth"), 10)}.
 */
public class GreaterThanOrEqualTo extends FunctionExpression {
    public GreaterThanOrEqualTo(Object left, Object right) {
        super(">=", left, right);
    }
}
