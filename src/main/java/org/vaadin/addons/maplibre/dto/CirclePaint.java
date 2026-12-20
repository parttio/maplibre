package org.vaadin.addons.maplibre.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import in.virit.color.Color;
import org.vaadin.addons.maplibre.dto.expressions.CaseExpression;
import org.vaadin.addons.maplibre.dto.expressions.Expression;

public class CirclePaint extends AbstractKebabCasedDto implements PaintProperties {
    private Object circleColor;
    @JsonProperty("circle-stroke-color")
    private Object circleStrokeColor;
    private Object circleRadius;
    @JsonProperty("circle-stroke-width")
    private Object circleStrokeWidth;
    @JsonProperty("circle-opacity")
    private Object circleOpacity;

    public Object getCircleColor() {
        return circleColor;
    }

    public void setCircleColor(String circleColor) {
        this.circleColor = circleColor;
    }

    public void setCircleColor(CaseExpression circleColor) {
        this.circleColor = circleColor;
    }

    public void setCircleColor(Color circleColor) {
        this.circleColor = circleColor;
    }

    /**
     * Sets the color as an expression, e.g. a {@code CaseExpression} based on a feature property.
     *
     * @param circleColor the expression
     */
    public void setCircleColor(Expression circleColor) {
        this.circleColor = circleColor;
    }

    public void setCircleStrokeColor(Color circleStrokeColor) {
        this.circleStrokeColor = circleStrokeColor;
    }

    /**
     * @return the stroke color as a String; {@code null} if not set or set as an expression
     */
    @JsonIgnore
    public String getCircleStrokeColor() {
        return circleStrokeColor == null || circleStrokeColor instanceof Expression
                ? null : circleStrokeColor.toString();
    }

    /**
     * @param circleStrokeColor an expression evaluating to a color ({@code circle-stroke-color})
     */
    public void setCircleStrokeColor(Expression circleStrokeColor) {
        this.circleStrokeColor = circleStrokeColor;
    }

    public void setCircleStrokeColor(String circleStrokeColor) {
        this.circleStrokeColor = circleStrokeColor;
    }

    public Object getCircleRadius() {
        return circleRadius;
    }

    public void setCircleRadius(Integer circleRadius) {
        this.circleRadius = circleRadius;
    }

    public void setCircleRadius(Double circleRadius) {
        this.circleRadius = circleRadius;
    }

    public void setCircleRadius(Expression circleRadius) {
        this.circleRadius = circleRadius;
    }

    /**
     * @return the stroke width if it is a plain number, otherwise (an expression or not set) {@code null}
     */
    @JsonIgnore
    public Double getCircleStrokeWidth() {
        return circleStrokeWidth instanceof Number n ? n.doubleValue() : null;
    }

    /**
     * @param circleStrokeWidth an expression evaluating to the stroke width in pixels
     *                          ({@code circle-stroke-width})
     */
    public void setCircleStrokeWidth(Expression circleStrokeWidth) {
        this.circleStrokeWidth = circleStrokeWidth;
    }

    public void setCircleStrokeWidth(Double circleStrokeWidth) {
        this.circleStrokeWidth = circleStrokeWidth;
    }

    public void setCircleStrokeWidth(Integer circleStrokeWidth) {
        this.circleStrokeWidth = circleStrokeWidth == null ? null : circleStrokeWidth.doubleValue();
    }

    /**
     * @return the opacity if it is a plain number, otherwise (an expression or not set) {@code null}
     */
    @JsonIgnore
    public Double getCircleOpacity() {
        return circleOpacity instanceof Number n ? n.doubleValue() : null;
    }

    /**
     * @param circleOpacity an expression evaluating to an opacity between 0 and 1
     *                      ({@code circle-opacity})
     */
    public void setCircleOpacity(Expression circleOpacity) {
        this.circleOpacity = circleOpacity;
    }

    public void setCircleOpacity(Double circleOpacity) {
        this.circleOpacity = circleOpacity;
    }

    public void setCircleOpacity(Integer circleOpacity) {
        this.circleOpacity = circleOpacity == null ? null : circleOpacity.doubleValue();
    }

}
