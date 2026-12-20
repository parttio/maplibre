package org.vaadin.addons.maplibre.dto.expressions;

import com.fasterxml.jackson.annotation.JsonValue;
import org.vaadin.addons.maplibre.dto.AbstractDto;

import java.util.ArrayList;
import java.util.List;

public class Interpolate extends AbstractDto implements Expression {

    private static class InterpolationMode {
        @JsonValue
        private final List<Object> arguments = new ArrayList<>();

        public static InterpolationMode linear() {
            InterpolationMode mode = new InterpolationMode();
            mode.arguments.add("linear");
            return mode;
        }

        // TODO create examples/tests
        public static InterpolationMode exponential(Object base) {
            InterpolationMode mode = new InterpolationMode();
            mode.arguments.add("exponential");
            mode.arguments.add(base);
            return mode;
        }

        // TODO create examples/tests
        public static InterpolationMode cubicBezier(Object x1, Object y1, Object x2, Object y2) {
            InterpolationMode mode = new InterpolationMode();
            mode.arguments.add("cubic-bezier");
            mode.arguments.add(x1);
            mode.arguments.add(y1);
            mode.arguments.add(x2);
            mode.arguments.add(y2);
            return mode;
        }

    }

    @JsonValue
    private final List<Object> arguments = new ArrayList<>();

    private Interpolate() {
        arguments.add("interpolate");
    }

    public static Interpolate exponential(double base) {
        Interpolate interpolate = new Interpolate();
        interpolate.arguments.add(InterpolationMode.exponential(base));
        return interpolate;
    }

    public static Interpolate linear() {
        Interpolate interpolate = new Interpolate();
        interpolate.arguments.add(InterpolationMode.linear());
        return interpolate;
    }

    public static Interpolate cubicBezier(double x1, double y1, double x2, double y2) {
        Interpolate interpolate = new Interpolate();
        interpolate.arguments.add(InterpolationMode.cubicBezier(x1, y1, x2, y2));
        return interpolate;
    }

    public Interpolate zoom(ZoomStep... zoom) {
        arguments.add(arr("zoom"));
        for (ZoomStep step : zoom) {
            arguments.add(Numbers.tidy(step.getZoomLevel()));
            arguments.add(step.getValue());
        }
        return this;
    }

    /**
     * Adds the stops of a zoom based interpolation as zoom level and value pairs. Whole number
     * zoom levels are serialized as integers.
     * <pre>{@code
     * Interpolate.exponential(1.4).zoomStops(12, 10, 16, 13.5)
     * }</pre>
     *
     * @param zoomsAndValues zoom, value, zoom, value... The zooms must be numbers (fractions
     *                       allowed), the values numbers, Strings, Colors or Expressions.
     * @return this
     * @throws IllegalArgumentException if the number of arguments is odd or a zoom is not a number
     */
    public Interpolate zoomStops(Object... zoomsAndValues) {
        if (zoomsAndValues.length % 2 != 0) {
            throw new IllegalArgumentException("Zoom stops must be zoom and value pairs, got "
                    + zoomsAndValues.length + " arguments");
        }
        arguments.add(arr("zoom"));
        for (int i = 0; i < zoomsAndValues.length; i += 2) {
            if (!(zoomsAndValues[i] instanceof Number zoom)) {
                throw new IllegalArgumentException("The zoom level at argument " + i + " must be a number, got "
                        + zoomsAndValues[i]);
            }
            arguments.add(Numbers.tidy(zoom.doubleValue()));
            arguments.add(zoomsAndValues[i + 1]);
        }
        return this;
    }

}
