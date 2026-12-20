package org.vaadin.addons.maplibre.merikartta;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.DescriptionList;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import org.springframework.beans.factory.annotation.Value;
import org.vaadin.addons.maplibre.MapLibre;
import org.vaadin.addons.maplibre.RenderedFeature;
import org.vaadin.firitin.components.popover.PopoverButton;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Set;

/**
 * The mtkgeo nautical chart (merikartta) in the add-on: MML's background map + terrain style
 * + nautical data read directly from a PMTiles archive ({@code pmtiles://} source).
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
 *     {@code meri.pmtiles} and {@code sprite/merisprite}, by default {@code https://md.paik.at/tiles/}.
 *     For local development e.g. the mtkgeo test server
 *     ({@code caddy run --config viewer/Caddyfile}): {@code http://localhost:8090/tiles/}.
 *     The server must allow CORS and HTTP range requests.</li>
 * </ul>
 */
@Route("merikartta")
public class MerikarttaView extends VerticalLayout {

    /** MML attributes that are not interesting when inspecting features. */
    private static final Set<String> IGNORED_PROPERTIES =
            Set.of("mtk_id", "sijaintitarkkuus", "korkeustarkkuus", "aineistolahde", "alkupvm");

    private final Checkbox inspector = new Checkbox("Inspector: klikkaus näyttää kohteen tiedot");
    private final Dialog inspectorDialog = new Dialog();

    public MerikarttaView(@Value("${mml.api-key:}") String mmlApiKey,
                          @Value("${mml.proxy-url:https://mml.paik.at}") String mmlProxyUrl,
                          @Value("${merikartta.data-url:https://md.paik.at/tiles/}") String dataUrl) {
        setSizeFull();
        setPadding(false);
        String style = MerikarttaStyle.json(mmlApiKey, mmlProxyUrl, dataUrl);
        MapLibre map = new MapLibre(new ByteArrayInputStream(style.getBytes(StandardCharsets.UTF_8)));
        map.setCenter(22.2462, 60.1755);
        map.setZoomLevel(12);
        map.setSizeFull();

        Checkbox speedLimits = new Checkbox("Nopeusrajoitusalueet", true);
        speedLimits.addValueChangeListener(e -> map.setLayersVisibleByPrefix("nopeusrajoitus", e.getValue()));
        inspector.addValueChangeListener(e -> {
            if (!e.getValue()) {
                inspectorDialog.close();
            }
        });
        VerticalLayout settings = new VerticalLayout(speedLimits, inspector);
        settings.setPadding(false);
        settings.setSpacing(false);

        PopoverButton settingsButton = new PopoverButton(() -> settings);
        settingsButton.setIcon(VaadinIcon.COG.create());
        settingsButton.setTooltipText("Karttatasot ja työkalut");
        settingsButton.getStyle()
                .setPosition(com.vaadin.flow.dom.Style.Position.ABSOLUTE)
                .setTop("10px").setLeft("10px").setZIndex(1)
                .setBackground("white")
                .setBoxShadow("0 1px 4px rgba(0, 0, 0, 0.3)");

        inspectorDialog.setModal(false);
        inspectorDialog.setDraggable(true);
        inspectorDialog.setResizable(true);
        inspectorDialog.setWidth("360px");
        // oikeaan reunaan, jottei peitä klikattua kohtaa
        inspectorDialog.setTop("60px");
        inspectorDialog.setLeft("calc(100vw - 400px)");
        inspectorDialog.setMaxHeight("70vh");
        Button close = new Button(VaadinIcon.CLOSE_SMALL.create(), e -> inspectorDialog.close());
        close.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
        inspectorDialog.getHeader().add(close);

        map.addMapClickListener(e -> {
            if (inspector.getValue()) {
                map.queryRenderedFeatures(e.getCoordinate(), 6, this::showFeatures);
            }
        });

        Div mapContainer = new Div(map, settingsButton);
        mapContainer.setSizeFull();
        mapContainer.getStyle().setPosition(com.vaadin.flow.dom.Style.Position.RELATIVE);
        addAndExpand(mapContainer);
    }

    private void showFeatures(List<RenderedFeature> features) {
        inspectorDialog.removeAll();
        inspectorDialog.setHeaderTitle(features.isEmpty() ? "Ei kohteita" : "Kohteet (" + features.size() + ")");
        boolean first = true;
        for (RenderedFeature f : features) {
            DescriptionList properties = new DescriptionList();
            f.properties().forEach((key, value) -> {
                if (!IGNORED_PROPERTIES.contains(key)) {
                    DescriptionList.Description description = new DescriptionList.Description(String.valueOf(value));
                    description.getStyle().setMargin("0");
                    properties.add(new DescriptionList.Term(key), description);
                }
            });
            properties.getStyle().set("display", "grid").set("grid-template-columns", "max-content 1fr")
                    .set("column-gap", "1em").set("margin", "0").set("font-size", "var(--lumo-font-size-s)");
            Details details = new Details(f.layerId() + " · " + f.source() + "/" + f.sourceLayer(), properties);
            details.setOpened(first);
            first = false;
            inspectorDialog.add(details);
        }
        inspectorDialog.open();
    }
}
