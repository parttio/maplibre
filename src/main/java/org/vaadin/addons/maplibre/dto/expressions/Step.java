package org.vaadin.addons.maplibre.dto.expressions;

/**
 * A stepped (discontinuous) function of an input number:
 * {@code ["step", input, output0, stop1, output1, ...]}. The output is {@code output0} below the
 * first stop, and the output of the last stop that is less than or equal to the input otherwise.
 * The outputs can be plain values or expressions.
 * <pre>{@code
 * Step.zoom("small text").from(14, new Concat(new Get("a"), " more"))
 * }</pre>
 */
public class Step extends FunctionExpression {

    /**
     * @param input        the input, e.g. {@link Zoom} or a {@link Get}
     * @param belowAllStops the output for input values below the first stop
     */
    public Step(Expression input, Object belowAllStops) {
        super("step", input, belowAllStops);
    }

    /**
     * Creates a step function of the zoom level.
     *
     * @param belowAllStops the output for zoom levels below the first stop
     * @return the step expression, add stops with {@link #from(double, Object)}
     */
    public static Step zoom(Object belowAllStops) {
        return new Step(new Zoom(), belowAllStops);
    }

    /**
     * Adds a stop. The stops must be added in ascending order.
     *
     * @param threshold the input value (e.g. zoom level) from which the output is used
     * @param output    the output from the threshold onwards
     * @return this
     */
    public Step from(double threshold, Object output) {
        addArgument(threshold == Math.rint(threshold) ? (Object) (long) threshold : (Object) threshold);
        addArgument(output);
        return this;
    }
}
