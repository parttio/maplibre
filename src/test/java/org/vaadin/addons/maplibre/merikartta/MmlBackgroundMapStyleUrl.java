package org.vaadin.addons.maplibre.merikartta;

/**
 * URL of MML's vector background map style. With an API key the style is loaded straight from
 * MML's open map services, without one through a caching proxy that adds the key on the server
 * (mtkgeo {@code mml-proxy}).
 */
final class MmlBackgroundMapStyleUrl {

    private static final String MML_URL = "https://avoin-karttakuva.maanmittauslaitos.fi";

    private static final String STYLE_PATH =
            "/vectortiles/stylejson/v20/backgroundmap.json?TileMatrixSet=WGS84_Pseudo-Mercator";

    private MmlBackgroundMapStyleUrl() {
    }

    /**
     * @param mmlApiKey   API key for MML's open map services, or blank to use the proxy
     * @param mmlProxyUrl base URL of the MML proxy used when no API key is given
     * @return the style URL
     */
    static String of(String mmlApiKey, String mmlProxyUrl) {
        if (mmlApiKey != null && !mmlApiKey.isBlank()) {
            return MML_URL + STYLE_PATH + "&api-key=" + mmlApiKey;
        }
        if (mmlProxyUrl == null || mmlProxyUrl.isBlank()) {
            throw new IllegalArgumentException("Neither MML API key nor MML proxy URL given");
        }
        String proxy = mmlProxyUrl.endsWith("/") ? mmlProxyUrl.substring(0, mmlProxyUrl.length() - 1) : mmlProxyUrl;
        return proxy + STYLE_PATH;
    }
}
