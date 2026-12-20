package org.vaadin.addons.maplibre.dto.expressions;

/**
 * A branch of a {@link CaseExpression} with an arbitrary condition expression (the modern
 * expression syntax), e.g. {@code new When(new EqualTo(new Get("kind"), "x"), "red")}. See
 * {@link PropertyEquals} for the shorthand of the most common condition.
 */
public class When extends Case {
    public When(Expression condition, Object result) {
        super(condition, result);
    }
}
