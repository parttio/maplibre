package org.vaadin.addons.maplibre.merikartta;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

/**
 * The Finnish nautical chart style from the mtkgeo project: a terrain map style on own vector
 * tiles from the Finnish topographic database (MTK, zoom levels 10-14) and MML's vector background
 * map (avoin-karttakuva.maanmittauslaitos.fi) on the zoom levels below, generalized contours,
 * and depth areas, contours, soundings, fairways and aids to navigation (Traficom,
 * Väylävirasto) from a PMTiles archive on top.
 * <p>
 * The style JSON is exported from the mtkgeo viewer with
 * {@code node tools/export-style.mjs merikartta-style.json "?oma&korkeus=korkeus-yleis"}
 * (re-export it after style changes there). The environment specific parts are placeholders:
 * {@code {MML_API_KEY}} and {@code {MERI_DATA_URL}}, the base URL that serves
 * {@code meri.pmtiles}, {@code mtk.pmtiles}, {@code korkeus-yleis.pmtiles} and {@code sprite/merisprite*}.
 * <p>
 * Without an API key the MML base map is loaded through a caching proxy that adds the key on
 * the server (mtkgeo {@code mml-proxy}, e.g. {@code https://mml.paik.at}).
 */
public final class MerikarttaStyle {

    private MerikarttaStyle() {
    }

    static final String MML_URL = "https://avoin-karttakuva.maanmittauslaitos.fi";

    /**
     * @param mmlApiKey   API key for MML's open map services, or blank to use the proxy
     * @param mmlProxyUrl MML proxy base URL used when no API key is given,
     *                    e.g. {@code https://mml.paik.at}
     * @param meriDataUrl base URL of the nautical data, e.g. {@code https://md.paik.at/tiles/}
     * @return the style JSON
     */
    public static String json(String mmlApiKey, String mmlProxyUrl, String meriDataUrl) {
        String base = meriDataUrl.endsWith("/") ? meriDataUrl : meriDataUrl + "/";
        String style;
        try (InputStream in = MerikarttaStyle.class.getResourceAsStream("merikartta-style.json")) {
            style = new String(in.readAllBytes(), StandardCharsets.UTF_8).replace("{MERI_DATA_URL}", base);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        if (mmlApiKey != null && !mmlApiKey.isBlank()) {
            return style.replace("{MML_API_KEY}", mmlApiKey);
        }
        if (mmlProxyUrl == null || mmlProxyUrl.isBlank()) {
            throw new IllegalArgumentException("Neither MML API key nor MML proxy URL given");
        }
        String proxy = mmlProxyUrl.endsWith("/") ? mmlProxyUrl.substring(0, mmlProxyUrl.length() - 1) : mmlProxyUrl;
        return style.replace("?api-key={MML_API_KEY}&", "?")
                .replace("?api-key={MML_API_KEY}", "")
                .replace("&api-key={MML_API_KEY}", "")
                .replace(MML_URL, proxy);
    }
}
