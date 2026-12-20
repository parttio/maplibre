package org.vaadin.addons.maplibre.dto.expressions;

/**
 * Inequality of two values comparison in the modern expression syntax: {@code ["!=", left, right]}. Unlike the legacy
 * filter classes ({@link Equals}, {@link NotEquals}), both operands are expressions or plain
 * values, e.g. {@code new NotEqualTo(new Get("depth"), 10)}.
 */
public class NotEqualTo extends FunctionExpression {
    public NotEqualTo(Object left, Object right) {
        super("!=", left, right);
    }
}
