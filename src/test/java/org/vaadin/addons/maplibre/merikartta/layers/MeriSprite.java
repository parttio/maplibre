package org.vaadin.addons.maplibre.merikartta.layers;

/**
 * The sprite sheets (icon sets) used by the nautical layers. A sprite is registered with an id
 * and its icons are referred to as {@code id:iconName}, e.g. {@code meri:beacon_by}.
 */
public final class MeriSprite {

    private MeriSprite() {
    }

    /** Own nautical symbols: beacons, rocks, leading marks. Served by the nautical data server. */
    public static final String MERI = "meri";

    /** General topographic map symbols, e.g. the cairn ({@code topo:SKum}). */
    public static final String TOPO = "topo";

    public static final String TOPO_URL = "https://virit.in/maastokartta/toposprite";

    /**
     * @param dataUrl base URL of the nautical data server
     * @return the URL of the own sprite sheet, without the file extension
     */
    public static String meriUrl(String dataUrl) {
        return (dataUrl.endsWith("/") ? dataUrl : dataUrl + "/") + "sprite/merisprite";
    }
}
