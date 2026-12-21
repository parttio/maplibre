package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.VectorMapSource;

/**
 * Own vector tiles from the Finnish topographic database (maastotietokanta, MTK) on zoom levels
 * 10-14, in the schema of MML's background map (same source layers and properties), from a single
 * {@code mtk.pmtiles} archive (mtkgeo {@code planetiler/Maastotietokanta.java}). The terrain style
 * and the copies of MML's layers ({@link TerrainStyle}) read this source from zoom level
 * {@link TerrainStyle#TERRAIN_ZOOM} on.
 */
public class MtkSource extends VectorMapSource {

    /** Id of the source in the map style. */
    public static final String ID = "mtk";

    /**
     * @param dataUrl base URL that serves {@code mtk.pmtiles}, e.g. {@code https://md.paik.at/tiles/}
     */
    public MtkSource(String dataUrl) {
        super("pmtiles://" + (dataUrl.endsWith("/") ? dataUrl : dataUrl + "/") + "mtk.pmtiles");
        setAttribution("Maanmittauslaitos (CC BY 4.0)");
    }
}
