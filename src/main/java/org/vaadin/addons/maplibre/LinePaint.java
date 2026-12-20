package org.vaadin.addons.maplibre;

import in.virit.color.Color;
import org.vaadin.addons.maplibre.dto.AbstractKebabCasedDto;
import org.vaadin.addons.maplibre.dto.PaintProperties;
import org.vaadin.addons.maplibre.dto.expressions.Expression;

public class LinePaint extends AbstractKebabCasedDto implements PaintProperties {

    Object lineColor;
    Object lineWidth;
    Object lineOpacity;
    Object linePattern;
    private int[] lineDasharray;

    public void setLineDasharray(int... dasharray) {
        this.lineDasharray = dasharray;
    }

    public int[] getLineDasharray() {
        return lineDasharray;
    }

    public LinePaint() {
    }

    public LinePaint(Color lineColor) {
        this.lineColor = lineColor;
    }

    public LinePaint(Color lineColor, Double lineWidth) {
        this.lineColor = lineColor;
        this.lineWidth = lineWidth;
    }

    public Object getLineWidth() {
        return lineWidth;
    }

    public Object getLineColor() {
        return lineColor;
    }

    /**
     * @param color the color as a CSS color string ({@code line-color})
     */
    public void setLineColor(String color) {
        this.lineColor = color;
    }

    /**
     * @param color the color ({@code line-color})
     */
    public void setLineColor(Color color) {
        this.lineColor = color;
    }

    /**
     * @param color an expression evaluating to a color ({@code line-color})
     */
    public void setLineColor(Expression color) {
        this.lineColor = color;
    }

    /**
     * @param lineWidth an expression evaluating to a width in pixels, e.g. an
     *                  {@link org.vaadin.addons.maplibre.dto.expressions.Interpolate} of the zoom
     *                  level ({@code line-width})
     */
    public void setLineWidth(Expression lineWidth) {
        this.lineWidth = lineWidth;
    }

    /**
     * @param lineWidth the width in pixels ({@code line-width})
     */
    public void setLineWidth(Double lineWidth) {
        this.lineWidth = lineWidth;
    }

    /**
     * @return the opacity, a number or an {@link Expression}
     */
    public Object getLineOpacity() {
        return lineOpacity;
    }

    /**
     * @param lineOpacity the opacity between 0 and 1 ({@code line-opacity})
     */
    public void setLineOpacity(double lineOpacity) {
        this.lineOpacity = lineOpacity;
    }

    /**
     * @param lineOpacity an expression evaluating to an opacity between 0 and 1 ({@code line-opacity})
     */
    public void setLineOpacity(Expression lineOpacity) {
        this.lineOpacity = lineOpacity;
    }

    /**
     * @return the pattern, an image name or an {@link Expression}
     */
    public Object getLinePattern() {
        return linePattern;
    }

    /**
     * @param linePattern the name of an image (from the sprite) that is repeated along the line
     *                    ({@code line-pattern})
     */
    public void setLinePattern(String linePattern) {
        this.linePattern = linePattern;
    }

    /**
     * @param linePattern an expression evaluating to an image name ({@code line-pattern})
     */
    public void setLinePattern(Expression linePattern) {
        this.linePattern = linePattern;
    }

}
