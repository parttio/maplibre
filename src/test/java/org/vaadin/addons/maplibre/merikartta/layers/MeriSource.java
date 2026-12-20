package org.vaadin.addons.maplibre.merikartta.layers;

import org.vaadin.addons.maplibre.dto.VectorMapSource;

/**
 * The nautical data (depth areas, contours, soundings, fairways, aids to navigation) of
 * Traficom and Väylävirasto, read directly from a single {@code meri.pmtiles} archive with HTTP
 * range requests. All the nautical layers of {@link MerikarttaLayers} read this source.
 */
public class MeriSource extends VectorMapSource {

    /** Id of the source in the map style. */
    public static final String ID = "meri";

    /**
     * @param dataUrl base URL that serves {@code meri.pmtiles}, e.g. {@code https://md.paik.at/tiles/}
     */
    public MeriSource(String dataUrl) {
        super("pmtiles://" + (dataUrl.endsWith("/") ? dataUrl : dataUrl + "/") + "meri.pmtiles");
        setAttribution("Traficom, Väylävirasto (CC BY 4.0)");
    }
}
