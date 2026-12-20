package org.vaadin.addons.maplibre.dto.expressions;

/**
 * The value of a feature property: {@code ["get", "property"]}.
 */
public class Get extends FunctionExpression {
    public Get(String propertyName) {
        super("get", propertyName);
    }
}
