package org.vaadin.addons.maplibre.dto.expressions;

/**
 * Converts a value to a string: {@code ["to-string", value]}.
 */
public class ToStringExpression extends FunctionExpression {
    public ToStringExpression(Object value) {
        super("to-string", value);
    }
}
