package org.vaadin.addons.maplibre.dto.expressions;

/**
 * Greater than comparison in the modern expression syntax: {@code [">", left, right]}. Unlike the legacy
 * filter classes ({@link Equals}, {@link NotEquals}), both operands are expressions or plain
 * values, e.g. {@code new GreaterThan(new Get("depth"), 10)}.
 */
public class GreaterThan extends FunctionExpression {
    public GreaterThan(Object left, Object right) {
        super(">", left, right);
    }
}
