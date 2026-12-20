package org.vaadin.addons.maplibre.dto.expressions;

/**
 * Less than comparison in the modern expression syntax: {@code ["<", left, right]}. Unlike the legacy
 * filter classes ({@link Equals}, {@link NotEquals}), both operands are expressions or plain
 * values, e.g. {@code new LessThan(new Get("depth"), 10)}.
 */
public class LessThan extends FunctionExpression {
    public LessThan(Object left, Object right) {
        super("<", left, right);
    }
}
