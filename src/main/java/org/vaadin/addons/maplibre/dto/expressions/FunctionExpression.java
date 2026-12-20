package org.vaadin.addons.maplibre.dto.expressions;

import com.fasterxml.jackson.annotation.JsonValue;
import org.vaadin.addons.maplibre.dto.AbstractDto;

import java.util.ArrayList;
import java.util.List;

/**
 * Base class for the expressions of the modern (MapLibre style spec 8) expression syntax, which are
 * serialized as a JSON array: the name of the expression followed by its arguments, e.g.
 * {@code ["get", "depth"]}. The arguments can be plain values (numbers, strings, colors) or other
 * expressions.
 * <p>
 * Note that the "legacy filter" classes ({@link Equals}, {@link In}, {@link NotEquals}) use a different,
 * older syntax ({@code ["==", "property", value]}). Don't mix the two syntaxes in one expression tree.
 * <p>
 * Specification: https://maplibre.org/maplibre-style-spec/expressions/
 */
public abstract class FunctionExpression extends AbstractDto implements Expression {

    private final String name;
    private final List<Object> arguments = new ArrayList<>();

    protected FunctionExpression(String name, Object... arguments) {
        this.name = name;
        for (Object argument : arguments) {
            this.arguments.add(argument);
        }
    }

    /**
     * Adds an argument to the end of the argument list.
     *
     * @param argument the argument, a plain value or an expression
     */
    protected void addArgument(Object argument) {
        arguments.add(argument);
    }

    @JsonValue
    private List<Object> expression() {
        List<Object> all = new ArrayList<>(arguments.size() + 1);
        all.add(name);
        all.addAll(arguments);
        return all;
    }
}
