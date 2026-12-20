package org.vaadin.addons.maplibre.dto.expressions;

/**
 * Helper for serializing numeric expression arguments so that whole numbers are written as integers.
 */
final class Numbers {

    private Numbers() {
    }

    static Object tidy(double number) {
        return number == Math.rint(number) && Math.abs(number) < 1e15 ? (Object) (long) number : (Object) number;
    }
}
