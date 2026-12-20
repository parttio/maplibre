package org.vaadin.addons.maplibre.dto.expressions;

/**
 * Equality of two values comparison in the modern expression syntax: {@code ["==", left, right]}. Unlike the legacy
 * filter classes ({@link Equals}, {@link NotEquals}), both operands are expressions or plain
 * values, e.g. {@code new EqualTo(new Get("depth"), 10)}.
 */
public class EqualTo extends FunctionExpression {
    public EqualTo(Object left, Object right) {
        super("==", left, right);
    }
}
