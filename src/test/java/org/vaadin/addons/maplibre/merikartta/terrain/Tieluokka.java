package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.Expression;
import org.vaadin.addons.maplibre.dto.expressions.InList;
import java.util.List;

/**
 * The three classes of numbered roads and the like: the feature classes and the zoom dependent
 * widths of the casing (black outline) and the fill (red).
 */
public enum Tieluokka {

    /** Main roads, only the numbered ones. */
    PAATIE(1, List.of(12111, 12112), 6, 6, 74, 3, 4, 70),
    /** Regional roads, numbered and unnumbered. */
    SEUTUTIE(2, List.of(12121, 12122), 6, 4, 53, 3, 2.5, 50),
    /** Connecting roads, numbered and unnumbered. */
    YHDYSTIE(3, List.of(12131, 12132), 6, 3, 30, 6, 1.5, 30);

    private final int number;
    private final List<Integer> codes;
    private final double casingZoom;
    private final double casingWidth;
    private final double casingWidthMax;
    private final double fillZoom;
    private final double fillWidth;
    private final double fillWidthMax;

    Tieluokka(int number, List<Integer> codes, double casingZoom, double casingWidth, double casingWidthMax,
              double fillZoom, double fillWidth, double fillWidthMax) {
        this.number = number;
        this.codes = codes;
        this.casingZoom = casingZoom;
        this.casingWidth = casingWidth;
        this.casingWidthMax = casingWidthMax;
        this.fillZoom = fillZoom;
        this.fillWidth = fillWidth;
        this.fillWidthMax = fillWidthMax;
    }

    /** @return 1, 2 or 3, used in the layer ids */
    public int getNumber() {
        return number;
    }

    /**
     * @return the filter of the class: the main roads only the numbered ones, the others all
     */
    public Expression filter() {
        Expression inClass = InList.property("kohdeluokka", codes);
        return this == PAATIE ? new All(Numbered.roads(), inClass) : inClass;
    }

    /** @return the width of the casing, from zoom level 6 to 20 */
    public Expression casingWidth() {
        return RoadWidth.of(casingZoom, casingWidth, 20, casingWidthMax);
    }

    /** @return the width of the fill, from the zoom level 3 or 6 to 20 */
    public Expression fillWidth() {
        return RoadWidth.of(fillZoom, fillWidth, 20, fillWidthMax);
    }
}
