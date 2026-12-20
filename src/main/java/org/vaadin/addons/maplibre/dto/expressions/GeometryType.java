package org.vaadin.addons.maplibre.dto.expressions;

/**
 * The type of the geometry of the feature, {@code "Point"}, {@code "LineString"} or
 * {@code "Polygon"} (also the Multi variants are reported as these): {@code ["geometry-type"]}.
 * Handy for separating polygons from lines in a source layer that contains both, e.g.
 * {@code new EqualTo(new GeometryType(), "Polygon")}.
 */
public class GeometryType extends FunctionExpression {
    public GeometryType() {
        super("geometry-type");
    }
}
