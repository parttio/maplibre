package org.vaadin.addons.maplibre.merikartta.layers;

/**
 * Ids of the layers of MML's background map style that the nautical chart relates to.
 */
public final class MmlBaseMapLayers {

    private MmlBaseMapLayers() {
    }

    /** Fill of lakes and the sea. */
    public static final String WATER = "vesisto_alue";

    /** The background fill of the map. */
    public static final String BACKGROUND = "background";

    /** Narrow streams. */
    public static final String WATER_STREAMS = "vesisto_viiva";

    /** Shoreline. */
    public static final String WATER_EDGE = "vesisto_alue_reuna";

    /** The place name labels: the nautical layers are placed below these. */
    public static final String PLACE_NAMES = "tienimet";

    /** Boat and ship routes of the base map; overlap with the nautical chart. */
    public static final String SHIPPING_ROUTES = "laiva ja venevaylat";

    /** The source of the base map. */
    public static final String SOURCE = "taustakartta";
}
