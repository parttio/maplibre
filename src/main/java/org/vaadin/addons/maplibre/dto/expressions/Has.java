package org.vaadin.addons.maplibre.dto.expressions;

/**
 * True if the feature has the property: {@code ["has", "property"]}.
 */
public class Has extends FunctionExpression {
    public Has(String propertyName) {
        super("has", propertyName);
    }
}
