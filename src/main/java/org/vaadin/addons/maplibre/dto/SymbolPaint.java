package org.vaadin.addons.maplibre.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import in.virit.color.Color;
import org.vaadin.addons.maplibre.dto.expressions.Expression;

public class SymbolPaint extends AbstractKebabCasedDto implements PaintProperties {
    @JsonProperty("text-color")
    private Object textColor;
    @JsonProperty("text-halo-color")
    private Object textHaloColor;
    @JsonProperty("text-halo-width")
    private Object textHaloWidth;
    private Object textOpacity;
    private Object iconOpacity;

    /**
     * @return the color as a String; {@code null} if not set or set as an expression
     */
    @JsonIgnore
    public String getTextColor() {
        return asString(textColor);
    }

    /**
     * @param textColor the color as a CSS color string ({@code text-color})
     */
    public void setTextColor(String textColor) {
        this.textColor = textColor;
    }

    /**
     * @param textColor the color ({@code text-color})
     */
    public void setTextColor(Color textColor) {
        this.textColor = textColor;
    }

    /**
     * @param textColor an expression evaluating to a color ({@code text-color})
     */
    public void setTextColor(Expression textColor) {
        this.textColor = textColor;
    }

    /**
     * @param textHaloColor the halo color ({@code text-halo-color})
     */
    public void setTextHaloColor(Color textHaloColor) {
        this.textHaloColor = textHaloColor;
    }

    /**
     * @return the halo color as a String; {@code null} if not set or set as an expression
     */
    @JsonIgnore
    public String getTextHaloColor() {
        return asString(textHaloColor);
    }

    /**
     * @param textHaloColor the halo color as a CSS color string ({@code text-halo-color})
     */
    public void setTextHaloColor(String textHaloColor) {
        this.textHaloColor = textHaloColor;
    }

    /**
     * @param textHaloColor an expression evaluating to a color ({@code text-halo-color})
     */
    public void setTextHaloColor(Expression textHaloColor) {
        this.textHaloColor = textHaloColor;
    }

    /**
     * @return the halo width if it is a plain number, otherwise (an expression or not set) {@code null}
     */
    @JsonIgnore
    public Number getTextHaloWidth() {
        return textHaloWidth instanceof Number n ? n : null;
    }

    /**
     * @param textHaloWidth the halo width in pixels ({@code text-halo-width})
     */
    public void setTextHaloWidth(Double textHaloWidth) {
        this.textHaloWidth = textHaloWidth;
    }

    /**
     * @param textHaloWidth the halo width in pixels ({@code text-halo-width})
     */
    public void setTextHaloWidth(Integer textHaloWidth) {
        this.textHaloWidth = textHaloWidth;
    }

    /**
     * @param textHaloWidth an expression evaluating to the halo width in pixels ({@code text-halo-width})
     */
    public void setTextHaloWidth(Expression textHaloWidth) {
        this.textHaloWidth = textHaloWidth;
    }

    /**
     * @return the text opacity, a number or an {@link Expression}
     */
    public Object getTextOpacity() {
        return textOpacity;
    }

    /**
     * @param textOpacity the opacity between 0 and 1 ({@code text-opacity})
     */
    public void setTextOpacity(double textOpacity) {
        this.textOpacity = textOpacity;
    }

    /**
     * @param textOpacity an expression evaluating to an opacity between 0 and 1 ({@code text-opacity})
     */
    public void setTextOpacity(Expression textOpacity) {
        this.textOpacity = textOpacity;
    }

    /**
     * @return the icon opacity, a number or an {@link Expression}
     */
    public Object getIconOpacity() {
        return iconOpacity;
    }

    /**
     * @param iconOpacity the opacity between 0 and 1 ({@code icon-opacity})
     */
    public void setIconOpacity(double iconOpacity) {
        this.iconOpacity = iconOpacity;
    }

    /**
     * @param iconOpacity an expression evaluating to an opacity between 0 and 1 ({@code icon-opacity})
     */
    public void setIconOpacity(Expression iconOpacity) {
        this.iconOpacity = iconOpacity;
    }

    private static String asString(Object color) {
        return color instanceof Expression || color == null ? null : color.toString();
    }

}
