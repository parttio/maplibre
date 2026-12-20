package org.vaadin.addons.maplibre.dto.expressions;

/**
 * Concatenates the arguments as strings: {@code ["concat", a, b, ...]}. Handy for composing
 * labels from feature properties and constant text.
 */
public class Concat extends FunctionExpression {
    public Concat(Object... parts) {
        super("concat", parts);
    }
}
