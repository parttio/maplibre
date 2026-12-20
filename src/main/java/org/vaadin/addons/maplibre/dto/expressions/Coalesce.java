package org.vaadin.addons.maplibre.dto.expressions;

/**
 * The first of the arguments that is not null: {@code ["coalesce", a, b, ...]}, e.g. a feature
 * property with a default value for features that lack it.
 */
public class Coalesce extends FunctionExpression {
    public Coalesce(Object... values) {
        super("coalesce", values);
    }
}
