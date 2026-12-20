package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.Color;
import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.MapLibre;
import org.vaadin.addons.maplibre.StyleLayerInfo;
import org.vaadin.addons.maplibre.dto.BackgroundPaint;
import org.vaadin.addons.maplibre.dto.expressions.Step;
import org.vaadin.addons.maplibre.merikartta.layers.MeriSprite;
import org.vaadin.addons.maplibre.merikartta.layers.MmlBaseMapLayers;
import org.vaadin.addons.maplibre.merikartta.layers.Vaylaalue;
import java.util.List;
import java.util.Set;

/**
 * The terrain map style (maastokarttatyyli) on top of MML's background map from zoom level
 * {@link #TERRAIN_ZOOM} on: MML's own land area, road and building layers end at that zoom level,
 * the background turns to the {@link #FOREST} color and the layers of this package take over.
 * Place names and the water areas of the background map stay. The colors and lines are ported
 * from the old fishing map ({@code finnishterrainmap} package) but select the features by the
 * feature class ({@link Kohdeluokka}) as MML's tiles group them to fewer layers.
 * <p>
 * The forest is not drawn as an area, it is the background color and the other land use areas are
 * drawn on top of it.
 * <p>
 * The style needs to know the layers of the background map (which ones to end, where to insert the
 * new ones), so the layers are added when the style has loaded, which is after the layers added
 * to the map synchronously at the time of the call. The place of every layer is an existing layer
 * though, so the final order of the layers does not depend on that: the area layers go below the
 * shoreline of the water areas, the line and symbol layers above the streams of the base map, and
 * the {@link Rantaviivat} above the fairway areas of the nautical chart.
 */
public class TerrainStyle {

    /** The zoom level from which MML's own base map is replaced by this terrain style. */
    public static final int TERRAIN_ZOOM = 12;

    /** The color of the forest (= the background) on the close zoom levels, lighter than MML's own. */
    public static final Color FOREST = HexColor.of("#eef5e6");

    /** The layers of MML's base map that stay visible also on the close zoom levels: water and names. */
    private static final Set<String> KEPT_BASE_LAYERS = Set.of(MmlBaseMapLayers.WATER, MmlBaseMapLayers.PLACE_NAMES,
            "nimisto-maasto-vedet", "nimisto", "nimisto_luonnopuistot", "nimisto_kunnat", "hallintorajat");

    /**
     * Applies the terrain style to the map once the style of the map has loaded. The map must show MML's
     * background map ({@link MmlBaseMapLayers}) and the sprite {@link MeriSprite#MERI}. The
     * {@link Rantaviivat} are placed right above the fairway areas of the nautical chart,
     * or on top of everything if the chart has not been added.
     *
     * @param map the map
     */
    public void applyTo(MapLibre map) {
        map.getStyleLayers(layers -> apply(map, layers));
    }

    private void apply(MapLibre map, List<StyleLayerInfo> layers) {
        paintForestBackground(map, layers);
        endBaseLayersAtTerrainZoom(map, layers);
        TerrainAreas.create().forEach(layer -> map.addSourceLayer(layer, MmlBaseMapLayers.WATER_EDGE));
        String aboveStreams = LayerOrder.idAfter(layers, MmlBaseMapLayers.WATER_STREAMS);
        TerrainLines.create().forEach(layer -> map.addSourceLayer(layer, aboveStreams));
        String aboveFairways = LayerOrder.idAfter(layers, Vaylaalue.ID);
        Rantaviivat.create().forEach(layer -> map.addSourceLayer(layer, aboveFairways));
    }

    /** The background is the base map color, and the forest color from the terrain zoom level on. */
    private void paintForestBackground(MapLibre map, List<StyleLayerInfo> layers) {
        layers.stream().filter(l -> MmlBaseMapLayers.BACKGROUND.equals(l.id())).findFirst().ifPresent(background -> {
            BackgroundPaint paint = new BackgroundPaint();
            paint.setBackgroundColor(Step.zoom(background.paint().get("background-color")).from(TERRAIN_ZOOM, FOREST));
            map.getLayer(background.id()).setPaint(paint);
        });
    }

    /**
     * MML's own layers, except the water, the names and the symbols, end at the terrain zoom level. The
     * shoreline of the water areas is kept as well: the edges of the terrain areas
     * contain it only partly, for example the edge of the rock and the sea is classified as an edge of the rock.
     */
    private void endBaseLayersAtTerrainZoom(MapLibre map, List<StyleLayerInfo> layers) {
        layers.stream()
                .filter(l -> MmlBaseMapLayers.SOURCE.equals(l.source()))
                .filter(l -> !"symbol".equals(l.type()))
                .filter(l -> !KEPT_BASE_LAYERS.contains(l.id()))
                .filter(l -> !MmlBaseMapLayers.WATER_EDGE.equals(l.id()))
                .forEach(l -> map.getLayer(l.id()).setMaxZoom(Math.min(l.maxZoom() == null ? 24 : l.maxZoom(), TERRAIN_ZOOM)));
    }
}
