package org.vaadin.addons.maplibre.merikartta.terrain;

import java.util.List;

/**
 * Base class of the terrain area layers that select their features by the feature class. Most of
 * the classes are found in two source layers of the background map ({@link MmlSourceLayers#MAASTO_ALUE}
 * and {@link MmlSourceLayers#MAANKAYTTO}), so each subclass is instantiated for both of them
 * ({@link #SOURCE_LAYERS}), the layer ids end with the source layer.
 */
public abstract class KohdeluokkaAlue extends TerrainFillLayer {

    /** The source layers that the feature classes of the areas are divided between. */
    public static final List<String> SOURCE_LAYERS = List.of(MmlSourceLayers.MAASTO_ALUE, MmlSourceLayers.MAANKAYTTO);

    /**
     * @param name        the name of the area type, the layer id is {@code mk-name-sourceLayer}
     * @param sourceLayer the source layer
     * @param codes       the feature classes of the area type
     */
    protected KohdeluokkaAlue(String name, String sourceLayer, int... codes) {
        super("mk-" + name + "-" + sourceLayer, sourceLayer, TerrainStyle.TERRAIN_ZOOM);
        setFilter(Kohdeluokka.in(codes));
    }
}
