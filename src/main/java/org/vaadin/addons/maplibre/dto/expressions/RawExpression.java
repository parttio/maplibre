package org.vaadin.addons.maplibre.dto.expressions;

import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Objects;

/**
 * An expression (or a legacy filter) as raw JSON values: Lists, Maps, Strings, numbers and Booleans,
 * serialized as is. For expressions read from an existing style, e.g. the filter of a layer
 * ({@link org.vaadin.addons.maplibre.StyleLayerInfo#filter()}), so they can be reused or combined
 * with the typed expressions, e.g. {@code new All(new Not(...), RawExpression.of(info.filter()))}.
 */
public final class RawExpression implements Expression {

    private final Object json;

    private RawExpression(Object json) {
        this.json = Objects.requireNonNull(json);
    }

    /**
     * @param json the expression as raw JSON values, e.g. {@code List.of("get", "name")}
     * @return the expression, or {@code null} if {@code json} is {@code null}
     */
    public static RawExpression of(Object json) {
        return json == null ? null : new RawExpression(json);
    }

    /**
     * @return the raw JSON value of the expression
     */
    @JsonValue
    public Object json() {
        return json;
    }

    @Override
    public String toString() {
        return String.valueOf(json);
    }
}
