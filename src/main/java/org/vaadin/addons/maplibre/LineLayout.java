package org.vaadin.addons.maplibre;

import com.fasterxml.jackson.annotation.JsonValue;
import org.vaadin.addons.maplibre.dto.AbstractKebabCasedDto;
import org.vaadin.addons.maplibre.dto.LayoutProperties;

public class LineLayout extends AbstractKebabCasedDto implements LayoutProperties {

    /**
     * The display of line endings, see {@code line-cap}.
     */
    public enum LineCap {
        butt, round, square
    }

    /**
     * The display of lines when joining, see {@code line-join}.
     */
    public enum LineJoin {
        bevel, round, miter;

        @Override
        @JsonValue
        public String toString() {
            return camelToKebabCase(name());
        }
    }

    LineCap lineCap;
    LineJoin lineJoin;

    public LineCap getLineCap() {
        return lineCap;
    }

    /**
     * @param lineCap the display of line endings ({@code line-cap})
     */
    public void setLineCap(LineCap lineCap) {
        this.lineCap = lineCap;
    }

    public LineJoin getLineJoin() {
        return lineJoin;
    }

    /**
     * @param lineJoin the display of lines when joining ({@code line-join})
     */
    public void setLineJoin(LineJoin lineJoin) {
        this.lineJoin = lineJoin;
    }
}
