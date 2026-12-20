package org.vaadin.addons.maplibre.dto.expressions;

import java.util.Collection;
import java.util.List;

/**
 * A literal value that is not interpreted as an expression, most importantly an array:
 * {@code ["literal", [1, 2, 3]]}.
 */
public class Literal extends FunctionExpression {
    public Literal(Object value) {
        super("literal", value);
    }

    public Literal(Collection<?> values) {
        super("literal", List.copyOf(values));
    }
}
