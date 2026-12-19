package org.vaadin.addons.maplibre.merikartta;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

/**
 * The Finnish nautical chart style from the mtkgeo project: MML's vector background map
 * (avoin-karttakuva.maanmittauslaitos.fi) with a terrain map style on close zoom levels,
 * and depth areas, contours, soundings, fairways and aids to navigation (Traficom,
 * Väylävirasto) from a PMTiles archive on top.
 * <p>
 * The style JSON is exported from the mtkgeo viewer with {@code tools/export-style.mjs}
 * (re-export it after style changes there). The environment specific parts are placeholders:
 * {@code {MML_API_KEY}} and {@code {MERI_DATA_URL}}, the base URL that serves
 * {@code meri.pmtiles} and {@code sprite/merisprite*}.
 */
public final class MerikarttaStyle {

    private MerikarttaStyle() {
    }

    /**
     * @param mmlApiKey   API key for MML's open map services
     * @param meriDataUrl base URL of the nautical data, e.g. {@code http://localhost:8090/tiles/}
     * @return the style JSON
     */
    public static String json(String mmlApiKey, String meriDataUrl) {
        if (mmlApiKey == null || mmlApiKey.isBlank()) {
            throw new IllegalArgumentException("MML API key missing (property mml.api-key or env MML_API_KEY)");
        }
        String base = meriDataUrl.endsWith("/") ? meriDataUrl : meriDataUrl + "/";
        try (InputStream in = MerikarttaStyle.class.getResourceAsStream("merikartta-style.json")) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8)
                    .replace("{MML_API_KEY}", mmlApiKey)
                    .replace("{MERI_DATA_URL}", base);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
