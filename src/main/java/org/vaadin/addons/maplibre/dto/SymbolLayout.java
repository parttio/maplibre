package org.vaadin.addons.maplibre.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import org.vaadin.addons.maplibre.dto.expressions.Expression;

public class SymbolLayout extends AbstractKebabCasedDto implements LayoutProperties {

    public enum IconAnchor {
        center, left, right, top, bottom, topLeft, topRight, bottomLeft, bottomRight;

        @Override
        @JsonValue
        public String toString() {
            return camelToKebabCase(name());
        }
    }

    private Object textField;
    private String[] textFont;
    private TextRotationAlignment textRotationAlignment;
    private TextTransform textTransform;
    private Object textSize;
    @JsonProperty("text-rotate")
    private Object textRotate;
    private Double textMaxAngle;
    private Boolean textAllowOverlap;
    private SymbolPlacement symbolPlacement;
    private Object iconImage;
    private Object iconSize;
    private Object iconRotate;
    private IconAnchor iconAnchor;
    private TextRotationAlignment iconRotationAlignment;
    private Boolean iconAllowOverlap;
    private Double symbolSpacing;
    private double[] textOffset;
    private Boolean textKeepUpright;

    public TextRotationAlignment getIconRotationAlignment() {
        return iconRotationAlignment;
    }

    public void setIconRotationAlignment(TextRotationAlignment iconRotationAlignment) {
        this.iconRotationAlignment = iconRotationAlignment;
    }

    public Object getIconSize() {
        return iconSize;
    }

    public Object getIconRotate() {
        return iconRotate;
    }

    public void setIconRotate(Number iconRotate) {
        this.iconRotate = iconRotate;
    }

    public void setIconRotate(Expression iconRotate) {
        this.iconRotate = iconRotate;
    }

    public void setIconSize(Number iconSize) {
        this.iconSize = iconSize;
    }

    public void setIconSize(Expression iconSize) {
        this.iconSize = iconSize;
    }

    public IconAnchor getIconAnchor() {
        return iconAnchor;
    }

    public void setIconAnchor(IconAnchor iconAnchor) {
        this.iconAnchor = iconAnchor;
    }

    /**
     * @return the text field, a String or an {@link Expression}
     */
    public Object getTextField() {
        return textField;
    }

    public void setTextField(String textField) {
        this.textField = textField;
    }

    /**
     * Sets the text of the labels as an expression, e.g. a {@code Concat} of feature properties.
     *
     * @param textField the expression
     */
    public void setTextField(Expression textField) {
        this.textField = textField;
    }

    public Double getSymbolSpacing() {
        return symbolSpacing;
    }

    /**
     * @param symbolSpacing the distance in pixels between repeated symbols (labels) along a line
     *                      ({@code symbol-spacing})
     */
    public void setSymbolSpacing(double symbolSpacing) {
        this.symbolSpacing = symbolSpacing;
    }

    public double[] getTextOffset() {
        return textOffset;
    }

    /**
     * Offsets the text from its anchor ({@code text-offset}). For labels along a line the y offset
     * moves the label to the side of the line.
     *
     * @param x offset to the right, in ems
     * @param y offset downwards, in ems
     */
    public void setTextOffset(double x, double y) {
        this.textOffset = new double[]{x, y};
    }

    public Boolean getTextKeepUpright() {
        return textKeepUpright;
    }

    /**
     * @param textKeepUpright whether line labels are flipped to keep the text upright
     *                        ({@code text-keep-upright})
     */
    public void setTextKeepUpright(Boolean textKeepUpright) {
        this.textKeepUpright = textKeepUpright;
    }

    public String[] getTextFont() {
        return textFont;
    }

    public void setTextFont(String... textFont) {
        this.textFont = textFont;
    }

    public TextRotationAlignment getTextRotationAlignment() {
        return textRotationAlignment;
    }

    public void setTextRotationAlignment(TextRotationAlignment textRotationAlignment) {
        this.textRotationAlignment = textRotationAlignment;
    }

    public TextTransform getTextTransform() {
        return textTransform;
    }

    public void setTextTransform(TextTransform textTransform) {
        this.textTransform = textTransform;
    }

    public Object getTextSize() {
        return textSize;
    }

    public void setTextSize(Double textSize) {
        this.textSize = textSize;
    }

    public void setTextSize(Integer textSize) {
        this.textSize = textSize;
    }

    public void setTextSize(Expression textSize) {
        this.textSize = textSize;
    }

    public SymbolPlacement getSymbolPlacement() {
        return symbolPlacement;
    }

    public void setSymbolPlacement(SymbolPlacement symbolPlacement) {
        this.symbolPlacement = symbolPlacement;
    }

    /**
     * @return the icon image, a String or an {@link Expression}
     */
    public Object getIconImage() {
        return iconImage;
    }

    public void setIconImage(String iconImage) {
        this.iconImage = iconImage;
    }

    /**
     * Selects the icon with an expression, e.g. a {@code CaseExpression} based on a feature property.
     *
     * @param iconImage the expression, evaluating to an image name
     */
    public void setIconImage(Expression iconImage) {
        this.iconImage = iconImage;
    }

    /**
     * @return the rotation if it is a plain number, otherwise (an expression or not set) {@code null}
     */
    @JsonIgnore
    public Integer getTextRotate() {
        return textRotate instanceof Number n ? n.intValue() : null;
    }

    /**
     * @param textRotate the rotation of the text clockwise, in degrees ({@code text-rotate})
     */
    public void setTextRotate(Number textRotate) {
        this.textRotate = textRotate;
    }

    /**
     * @param textRotate an expression evaluating to the rotation of the text clockwise, in
     *                   degrees, e.g. based on a feature property ({@code text-rotate})
     */
    public void setTextRotate(Expression textRotate) {
        this.textRotate = textRotate;
    }

    public Double getTextMaxAngle() {
        return textMaxAngle;
    }

    /**
     * @param textMaxAngle the maximum angle change in degrees between adjacent characters of a
     *                     label along a line ({@code text-max-angle})
     */
    public void setTextMaxAngle(double textMaxAngle) {
        this.textMaxAngle = textMaxAngle;
    }

    public Boolean getIconAllowOverlap() {
        return iconAllowOverlap;
    }

    public void setIconAllowOverlap(Boolean iconAllowOverlap) {
        this.iconAllowOverlap = iconAllowOverlap;
    }

    public Boolean getTextAllowOverlap() {
        return textAllowOverlap;
    }

    public void setTextAllowOverlap(Boolean textAllowOverlap) {
        this.textAllowOverlap = textAllowOverlap;
    }

    /**
     * https://maplibre.org/maplibre-style-spec/layers/#text-rotation-alignment
     */
    public enum TextRotationAlignment {
        map, viewport, viewportGlyph, auto;

        @Override
        @JsonValue
        public String toString() {
            return camelToKebabCase(name());
        }
    }

    /**
     * https://maplibre.org/maplibre-style-spec/layers/#icon-rotation-alignment
     */
    public enum RotationAlignment {
        map, viewport, auto;

        @Override
        @JsonValue
        public String toString() {
            return camelToKebabCase(name());
        }
    }

    /**
     * https://maplibre.org/maplibre-style-spec/layers/#layout-symbol-text-transform
     */
    public enum TextTransform {none, uppercase, lowercase}

    /**
     * https://maplibre.org/maplibre-style-spec/layers/#layout-symbol-symbol-placement
     */
    public enum SymbolPlacement {
        point, line, lineCenter;

        @Override
        @JsonValue
        public String toString() {
            return camelToKebabCase(name());
        }
    }
}
