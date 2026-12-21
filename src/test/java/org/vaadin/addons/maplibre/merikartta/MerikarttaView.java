package org.vaadin.addons.maplibre.merikartta;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import org.springframework.beans.factory.annotation.Value;

/**
 * The mtkgeo nautical chart (merikartta) in the add-on: a terrain map style on own vector tiles
 * from the Finnish topographic database (zoom levels 10-14, MML's background map below that),
 * generalized contours, and nautical data, all read directly from PMTiles archives
 * ({@code pmtiles://} sources).
 * <p>
 * A floating settings button opens a popover where the speed limit areas can be toggled and
 * an inspector turned on: with the inspector on, clicking the map shows the properties of the
 * features under the click.
 * <p>
 * Configuration (application.properties, system properties or environment variables):
 * <ul>
 *     <li>{@code mml.api-key} / {@code MML_API_KEY}: optional API key for MML's open map
 *     services. Without it the base map is loaded through the MML proxy below.</li>
 *     <li>{@code mml.proxy-url} / {@code MML_PROXY_URL}: caching MML proxy that adds the API key
 *     on the server (mtkgeo {@code mml-proxy}), by default {@code https://mml.paik.at}</li>
 *     <li>{@code merikartta.data-url} / {@code MERIKARTTA_DATA_URL}: base URL serving
 *     {@code meri.pmtiles}, {@code mtk.pmtiles}, {@code korkeus-yleis.pmtiles} and
 *     {@code sprite/merisprite}, by default {@code https://md.paik.at/tiles/}.
 *     For local development e.g. the mtkgeo test server
 *     ({@code caddy run --config viewer/Caddyfile}): {@code http://localhost:8090/tiles/}.
 *     The server must allow CORS and HTTP range requests.</li>
 * </ul>
 */
@Route("merikartta")
public class MerikarttaView extends VerticalLayout {

    /** Pixel radius around the click within which features are inspected. */
    private static final int INSPECT_RADIUS = 6;

    public MerikarttaView(@Value("${mml.api-key:}") String mmlApiKey,
                          @Value("${mml.proxy-url:https://mml.paik.at}") String mmlProxyUrl,
                          @Value("${merikartta.data-url:https://md.paik.at/tiles/}") String dataUrl) {
        setSizeFull();
        setPadding(false);

        MerikarttaMap map = new MerikarttaMap(MerikarttaStyle.json(mmlApiKey, mmlProxyUrl, dataUrl));
        InspectorDialog inspectorDialog = new InspectorDialog();
        MapSettings settings = new MapSettings(map, inspectorDialog);

        map.addMapClickListener(e -> {
            if (settings.isInspectorEnabled()) {
                map.queryRenderedFeatures(e.getCoordinate(), INSPECT_RADIUS, inspectorDialog::showFeatures);
            }
        });

        addAndExpand(new MapWithOverlays(map, new FloatingSettingsButton(settings)));
    }
}
