package org.vaadin.addons.maplibre.dto.expressions;

/**
 * Less than or equal to comparison in the modern expression syntax: {@code ["<=", left, right]}. Unlike the legacy
 * filter classes ({@link Equals}, {@link NotEquals}), both operands are expressions or plain
 * values, e.g. {@code new LessThanOrEqualTo(new Get("depth"), 10)}.
 */
public class LessThanOrEqualTo extends FunctionExpression {
    public LessThanOrEqualTo(Object left, Object right) {
        super("<=", left, right);
    }
}
