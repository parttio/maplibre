package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.VectorMapSource;

/**
 * Generalized contour lines for the small zoom levels (6-11) from a {@code korkeus-yleis.pmtiles}
 * archive (mtkgeo {@code tools/yleiskayrat.sh} and {@code planetiler/Yleiskayrat.java}): computed
 * from a smoothed elevation model, so that small hills and hollows disappear but fells and valleys
 * stay. Source layer {@code korkeuskayra}, property {@code korkeus} in meters: 100 m contours from
 * zoom level 6, 50 m from 9, 20 m from 10 and 10 m from 11.
 */
public class KorkeusSource extends VectorMapSource {

    /** Id of the source in the map style. */
    public static final String ID = "korkeus";

    /** The source layer of the contours. */
    public static final String KORKEUSKAYRA = "korkeuskayra";

    /**
     * @param dataUrl base URL that serves {@code korkeus-yleis.pmtiles}, e.g. {@code https://md.paik.at/tiles/}
     */
    public KorkeusSource(String dataUrl) {
        super("pmtiles://" + (dataUrl.endsWith("/") ? dataUrl : dataUrl + "/") + "korkeus-yleis.pmtiles");
        setAttribution("Maanmittauslaitos (CC BY 4.0)");
    }
}
