package org.vaadin.addons.maplibre.dto;

import in.virit.color.Color;

public class SymbolPaint extends AbstractKebabCasedDto {
    private String textColor;
    private String textHaloColor;
    private Number textHaloWidth;

    public String getTextColor() {
        return textColor;
    }

    public void setTextColor(String textColor) {
        this.textColor = textColor;
    }

    public void setTextColor(Color textColor) {
        this.textColor = textColor.toString();
    }

    public void setTextHaloColor(Color textHaloColor) {
        this.textHaloColor = textHaloColor.toString();
    }

    public String getTextHaloColor() {
        return textHaloColor;
    }

    public void setTextHaloColor(String textHaloColor) {
        this.textHaloColor = textHaloColor;
    }

    public Number getTextHaloWidth() {
        return textHaloWidth;
    }

    public void setTextHaloWidth(Double textHaloWidth) {
        this.textHaloWidth = textHaloWidth;
    }

    public void setTextHaloWidth(Integer textHaloWidth) {
        this.textHaloWidth = textHaloWidth;
    }

}
