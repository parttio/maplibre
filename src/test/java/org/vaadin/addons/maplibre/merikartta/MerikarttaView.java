package org.vaadin.addons.maplibre.merikartta;

import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import org.springframework.beans.factory.annotation.Value;
import org.vaadin.addons.maplibre.MapLibre;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

/**
 * The mtkgeo nautical chart (merikartta) in the add-on: MML's background map + terrain style
 * + nautical data read directly from a PMTiles archive ({@code pmtiles://} source).
 * <p>
 * Configuration (application.properties, system properties or environment variables):
 * <ul>
 *     <li>{@code mml.api-key} / {@code MML_API_KEY}: API key for MML's open map services</li>
 *     <li>{@code merikartta.data-url} / {@code MERIKARTTA_DATA_URL}: base URL serving
 *     {@code meri.pmtiles} and {@code sprite/merisprite}, by default the mtkgeo test server
 *     ({@code caddy run --config viewer/Caddyfile}) on localhost. The server must allow
 *     CORS and HTTP range requests.</li>
 * </ul>
 */
@Route("merikartta")
public class MerikarttaView extends VerticalLayout {

    public MerikarttaView(@Value("${mml.api-key:}") String mmlApiKey,
                          @Value("${merikartta.data-url:http://localhost:8090/tiles/}") String dataUrl) {
        setSizeFull();
        setPadding(false);
        if (mmlApiKey.isBlank()) {
            add(new Paragraph("MML API key missing: set property mml.api-key or environment variable MML_API_KEY."));
            return;
        }
        String style = MerikarttaStyle.json(mmlApiKey, dataUrl);
        MapLibre map = new MapLibre(new ByteArrayInputStream(style.getBytes(StandardCharsets.UTF_8)));
        map.setCenter(22.2462, 60.1755);
        map.setZoomLevel(12);
        map.setSizeFull();
        addAndExpand(map);
    }
}
