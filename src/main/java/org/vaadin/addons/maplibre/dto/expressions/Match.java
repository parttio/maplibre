package org.vaadin.addons.maplibre.dto.expressions;

import java.util.Collection;
import java.util.List;

/**
 * Selects an output by comparing an input to labels:
 * {@code ["match", input, label1, output1, [label2, label3], output2, ..., fallback]}. Each label
 * is a single value, or a list of values (any of which matches) and the labels must be literal
 * numbers or strings, not expressions. The fallback is mandatory and must be added last with
 * {@link #otherwise(Object)}.
 * <pre>{@code
 * new Match(new Get("kohdeluokka"))
 *         .when(32612, "#bbd897")
 *         .whenAny(List.of(32800, 32801), "#FDF27C")
 *         .otherwise("#FFD980")
 * }</pre>
 */
public class Match extends FunctionExpression {

    /**
     * @param input the value that is compared to the labels, e.g. a {@link Get}
     */
    public Match(Object input) {
        super("match", input);
    }

    /**
     * Adds a branch that is selected when the input equals the label.
     *
     * @param label  a single number or string
     * @param output the output, a plain value or an expression
     * @return this
     */
    public Match when(Object label, Object output) {
        addArgument(label);
        addArgument(output);
        return this;
    }

    /**
     * Adds a branch that is selected when the input equals any of the labels.
     *
     * @param labels numbers or strings
     * @param output the output, a plain value or an expression
     * @return this
     */
    public Match whenAny(Collection<?> labels, Object output) {
        addArgument(List.copyOf(labels));
        addArgument(output);
        return this;
    }

    /**
     * Adds the fallback output, used when no label matches. Must be the last call.
     *
     * @param fallback the output, a plain value or an expression
     * @return this
     */
    public Match otherwise(Object fallback) {
        addArgument(fallback);
        return this;
    }
}
