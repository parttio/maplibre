package org.vaadin.addons.maplibre.merikartta.terrain;

/**
 * Source layers of the {@code taustakartta} vector source of MML's background map that the
 * terrain style reads. The tiles use the old MTK feature class codes ({@link Kohdeluokka}).
 */
public final class MmlSourceLayers {

    private MmlSourceLayers() {
    }

    /** Terrain areas: marshes, rocks, sand, stony areas. */
    public static final String MAASTO_ALUE = "maasto_alue";

    /** Land use areas: fields, parks, sports areas. Some classes are here, some in {@link #MAASTO_ALUE}. */
    public static final String MAANKAYTTO = "maankaytto";

    /** Roads, paths, airports. */
    public static final String LIIKENNE = "liikenne";

    /** Edges of the terrain areas (shorelines, field edges). */
    public static final String MAASTOALUEEN_REUNA = "maastoaluereuna";

    /** Narrow streams. */
    public static final String VESISTO_VIIVA = "vesisto_viiva";

    /** Lakes, the sea and basins. */
    public static final String VESISTO_ALUE = "vesisto_alue";

    /** Contour lines. */
    public static final String KORKEUS = "korkeus";

    /** Line features of the terrain, e.g. steep slopes. */
    public static final String MAASTO_VIIVA = "maasto_viiva";

    /** Point features of the terrain: boulders, springs, rocks. */
    public static final String MAASTO_PISTE = "maasto_piste";

    /** Buildings. */
    public static final String RAKENNUS = "rakennus";

    /** Structures: power lines, pylons, piers. */
    public static final String RAKENNELMA = "rakennelma";

    /** Map symbols with a direction: vegetation, flow arrows, power line markers. */
    public static final String SYMBOLI = "symboli";
}
