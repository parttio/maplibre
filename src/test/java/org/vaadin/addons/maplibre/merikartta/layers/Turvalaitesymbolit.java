package org.vaadin.addons.maplibre.merikartta.layers;

import java.util.ArrayList;
import java.util.List;

/**
 * The {@code symboli} codes of the aids to navigation (turvalaitteet) of Väylävirasto, grouped
 * by the way they are drawn on the chart.
 */
public final class Turvalaitesymbolit {

    private Turvalaitesymbolit() {
    }

    /** Lateral marks of the starboard side (green). */
    public static final List<String> LATERAALI_VIHREA = List.of("c", "d", "I");

    /** Lateral marks of the port side (red). */
    public static final List<String> LATERAALI_PUNAINEN = List.of("a", "G", "b");

    /** Cardinal mark: east (black-yellow-black). */
    public static final List<String> KARDINAALI_ITA = List.of("k", "l", "Q");

    /** Cardinal mark: west (yellow-black-yellow). */
    public static final List<String> KARDINAALI_LANSI = List.of("j", "O", "i");

    /** Cardinal mark: north (black-yellow). */
    public static final List<String> KARDINAALI_POHJOINEN = List.of("K", "f", "9");

    /** Cardinal mark: south (yellow-black). */
    public static final List<String> KARDINAALI_ETELA = List.of("A", "h", "M", "g", "N");

    /** Cairn (kummeli). */
    public static final String KUMMELI = "w";

    /** Leading mark (linjamerkki). */
    public static final String LINJAMERKKI = "s";

    /** All lateral marks. */
    public static List<String> lateraalit() {
        List<String> all = new ArrayList<>(LATERAALI_VIHREA);
        all.addAll(LATERAALI_PUNAINEN);
        return all;
    }

    /** All the symbols that have a layer of their own; the rest are drawn by the catch-all layer. */
    public static List<String> kasitellyt() {
        List<String> all = new ArrayList<>();
        all.add(KUMMELI);
        all.add(LINJAMERKKI);
        all.addAll(lateraalit());
        all.addAll(KARDINAALI_ITA);
        all.addAll(KARDINAALI_LANSI);
        all.addAll(KARDINAALI_POHJOINEN);
        all.addAll(KARDINAALI_ETELA);
        return all;
    }
}
