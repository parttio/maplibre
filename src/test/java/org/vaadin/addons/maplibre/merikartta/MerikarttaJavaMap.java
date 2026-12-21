package org.vaadin.addons.maplibre.merikartta;

import org.vaadin.addons.maplibre.MapLibre;
import org.vaadin.addons.maplibre.merikartta.layers.MerikarttaLayers;
import org.vaadin.addons.maplibre.merikartta.layers.MeriSource;
import org.vaadin.addons.maplibre.merikartta.layers.MeriSprite;
import org.vaadin.addons.maplibre.merikartta.layers.MmlBaseMapLayers;
import org.vaadin.addons.maplibre.merikartta.layers.WaterColoring;
import org.vaadin.addons.maplibre.merikartta.terrain.KorkeusSource;
import org.vaadin.addons.maplibre.merikartta.terrain.MtkSource;
import org.vaadin.addons.maplibre.merikartta.terrain.TerrainStyle;

/**
 * The nautical chart map built with the typed Java API: MML's background map style loaded from
 * a URL, with the nautical layers ({@link MerikarttaLayers}) inserted below its place name
 * labels, and the terrain style ({@link TerrainStyle}) on own topographic database tiles
 * ({@link MtkSource}) and generalized contours ({@link KorkeusSource}) for the closer zoom levels. Initially showing
 * the Turku archipelago.
 *
 * @see MerikarttaMap the same map from a style JSON
 */
class MerikarttaJavaMap extends MapLibre {

    MerikarttaJavaMap(String baseStyleUrl, String dataUrl) {
        super(baseStyleUrl);
        setCenter(22.2462, 60.1755);
        setZoomLevel(12);
        addCustomAttribution("Maanmittauslaitos (CC BY 4.0)");

        addSprite(MeriSprite.MERI, MeriSprite.meriUrl(dataUrl));
        addSprite(MeriSprite.TOPO, MeriSprite.TOPO_URL);
        addSource(MeriSource.ID, new MeriSource(dataUrl));
        addSource(MtkSource.ID, new MtkSource(dataUrl));
        addSource(KorkeusSource.ID, new KorkeusSource(dataUrl));

        new WaterColoring().applyTo(this);
        getLayer(MmlBaseMapLayers.SHIPPING_ROUTES).remove();
        new MerikarttaLayers().addTo(this, MmlBaseMapLayers.PLACE_NAMES);
        new TerrainStyle().applyTo(this);
    }
}
