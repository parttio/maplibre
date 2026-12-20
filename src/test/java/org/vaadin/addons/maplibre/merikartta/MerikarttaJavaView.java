package org.vaadin.addons.maplibre.merikartta;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import org.springframework.beans.factory.annotation.Value;

/**
 * The mtkgeo nautical chart (merikartta) built with the typed Java API of the add-on instead of
 * a style JSON: the layers are descriptive classes in {@code merikartta.layers}. The terrain
 * style of the {@link MerikarttaView} is not included. Uses the same configuration properties
 * as {@link MerikarttaView}.
 */
@Route("merikartta-java")
public class MerikarttaJavaView extends VerticalLayout {

    /** Pixel radius around the click within which features are inspected. */
    private static final int INSPECT_RADIUS = 6;

    public MerikarttaJavaView(@Value("${mml.api-key:}") String mmlApiKey,
                              @Value("${mml.proxy-url:https://mml.paik.at}") String mmlProxyUrl,
                              @Value("${merikartta.data-url:https://md.paik.at/tiles/}") String dataUrl) {
        setSizeFull();
        setPadding(false);

        MerikarttaJavaMap map = new MerikarttaJavaMap(MmlBackgroundMapStyleUrl.of(mmlApiKey, mmlProxyUrl), dataUrl);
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
