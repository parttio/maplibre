package org.vaadin.addons.maplibre.dto;

import in.virit.color.Color;
import org.vaadin.addons.maplibre.dto.expressions.Expression;

/**
 * Paint properties of a background layer, the layer that fills the whole map with a color or a
 * pattern below the other layers. Typically applied to the {@code background} layer of a style
 * loaded from a URL with {@link org.vaadin.addons.maplibre.Layer#setPaint(PaintProperties)}.
 */
public class BackgroundPaint extends AbstractKebabCasedDto implements PaintProperties {

    private Object backgroundColor;
    private Object backgroundOpacity;
    private Object backgroundPattern;

    public BackgroundPaint() {
    }

    /**
     * @param backgroundColor the color ({@code background-color})
     */
    public BackgroundPaint(Color backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    /**
     * @return the color, a String, {@link Color}, an {@link Expression} or any raw value
     * (e.g. read from a style) or null if not set
     */
    public Object getBackgroundColor() {
        return backgroundColor;
    }

    /**
     * @param backgroundColor the color as a CSS color string ({@code background-color})
     */
    public void setBackgroundColor(String backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    /**
     * @param backgroundColor the color ({@code background-color})
     */
    public void setBackgroundColor(Color backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    /**
     * @param backgroundColor an expression evaluating to a color, e.g. a
     *                        {@link org.vaadin.addons.maplibre.dto.expressions.Step} of the zoom
     *                        level ({@code background-color})
     */
    public void setBackgroundColor(Expression backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    /**
     * @return the opacity, a number or an {@link Expression}
     */
    public Object getBackgroundOpacity() {
        return backgroundOpacity;
    }

    /**
     * @param backgroundOpacity the opacity between 0 and 1 ({@code background-opacity})
     */
    public void setBackgroundOpacity(double backgroundOpacity) {
        this.backgroundOpacity = backgroundOpacity;
    }

    /**
     * @param backgroundOpacity an expression evaluating to an opacity between 0 and 1
     *                          ({@code background-opacity})
     */
    public void setBackgroundOpacity(Expression backgroundOpacity) {
        this.backgroundOpacity = backgroundOpacity;
    }

    /**
     * @return the pattern, an image name or an {@link Expression}
     */
    public Object getBackgroundPattern() {
        return backgroundPattern;
    }

    /**
     * @param backgroundPattern the name of an image (from the sprite) that is repeated over the
     *                          background ({@code background-pattern})
     */
    public void setBackgroundPattern(String backgroundPattern) {
        this.backgroundPattern = backgroundPattern;
    }

    /**
     * @param backgroundPattern an expression evaluating to an image name
     *                          ({@code background-pattern})
     */
    public void setBackgroundPattern(Expression backgroundPattern) {
        this.backgroundPattern = backgroundPattern;
    }
}
