package org.vaadin.addons.maplibre.dto.expressions;

import java.util.Collection;
import java.util.List;

/**
 * True if the value of the input expression is one of the given values, in the modern expression
 * syntax: {@code ["in", input, ["literal", [a, b, c]]]}. Unlike the legacy {@link In}, the input
 * can be any expression, typically a {@link Get}.
 */
public class InList extends FunctionExpression {

    public InList(Expression input, Collection<?> values) {
        super("in", input, new Literal(List.copyOf(values)));
    }

    public InList(Expression input, Object... values) {
        this(input, List.of(values));
    }

    /**
     * Shorthand for the common case: the value of a feature property is one of the values.
     *
     * @param propertyName the property
     * @param values       the accepted values
     * @return the expression
     */
    public static InList property(String propertyName, Collection<?> values) {
        return new InList(new Get(propertyName), values);
    }
}
