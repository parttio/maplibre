package org.vaadin.addons.maplibre;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import in.virit.color.Color;
import org.vaadin.addons.maplibre.dto.AbstractKebabCasedDto;
import org.vaadin.addons.maplibre.dto.PaintProperties;
import org.vaadin.addons.maplibre.dto.expressions.Expression;

public class FillPaint extends AbstractKebabCasedDto implements PaintProperties {

    Object fillColor;
    @JsonProperty("fill-opacity")
    private Object fillOpacity;
    Object fillOutlineColor;
    Object fillPattern;

    public FillPaint() {
    }

    public FillPaint(String fillColor) {
        this.fillColor = Color.parseCssColor(fillColor).toString();
    }
    public FillPaint(Color fillColor) {
        this.fillColor = fillColor;
    }
    public FillPaint(Color fillColor, Double fillOpacity) {
        this.fillColor = fillColor.toString();
        this.fillOpacity = fillOpacity;
    }

    /**
     * @return the opacity if it is a plain number, otherwise (an expression or not set) {@code null}
     */
    @JsonIgnore
    public Double getFillOpacity() {
        return fillOpacity instanceof Number n ? n.doubleValue() : null;
    }

    /**
     * @param fillOpacity the opacity between 0 and 1 ({@code fill-opacity})
     */
    public void setFillOpacity(double fillOpacity) {
        this.fillOpacity = fillOpacity;
    }

    /**
     * @param fillOpacity an expression evaluating to an opacity between 0 and 1, e.g. an
     *                    {@link org.vaadin.addons.maplibre.dto.expressions.Interpolate} of the zoom
     *                    level ({@code fill-opacity})
     */
    public void setFillOpacity(Expression fillOpacity) {
        this.fillOpacity = fillOpacity;
    }

    public Object getFillColor() {
        return fillColor;
    }

    /**
     * @param fillColor the color as a CSS color string ({@code fill-color})
     */
    public void setFillColor(String fillColor) {
        this.fillColor = fillColor;
    }

    /**
     * @param fillColor the color ({@code fill-color})
     */
    public void setFillColor(Color fillColor) {
        this.fillColor = fillColor;
    }

    /**
     * @param fillColor an expression evaluating to a color ({@code fill-color})
     */
    public void setFillColor(Expression fillColor) {
        this.fillColor = fillColor;
    }

    /**
     * @return the outline color, a String, {@link Color} or {@link Expression}
     */
    public Object getFillOutlineColor() {
        return fillOutlineColor;
    }

    /**
     * @param fillOutlineColor the outline color as a CSS color string ({@code fill-outline-color})
     */
    public void setFillOutlineColor(String fillOutlineColor) {
        this.fillOutlineColor = fillOutlineColor;
    }

    /**
     * @param fillOutlineColor the outline color ({@code fill-outline-color})
     */
    public void setFillOutlineColor(Color fillOutlineColor) {
        this.fillOutlineColor = fillOutlineColor;
    }

    /**
     * @param fillOutlineColor an expression evaluating to a color ({@code fill-outline-color})
     */
    public void setFillOutlineColor(Expression fillOutlineColor) {
        this.fillOutlineColor = fillOutlineColor;
    }

    /**
     * @return the pattern, an image name or an {@link Expression}
     */
    public Object getFillPattern() {
        return fillPattern;
    }

    /**
     * @param fillPattern the name of an image (from the sprite) that is repeated to fill the area
     *                    ({@code fill-pattern})
     */
    public void setFillPattern(String fillPattern) {
        this.fillPattern = fillPattern;
    }

    /**
     * @param fillPattern an expression evaluating to an image name ({@code fill-pattern})
     */
    public void setFillPattern(Expression fillPattern) {
        this.fillPattern = fillPattern;
    }
}
