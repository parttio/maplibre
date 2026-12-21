package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.LayerDefinition;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/**
 * The terrain area layers, drawn below the water areas of the background map: scrub, marshes, fields,
 * parks, rocks, patterned areas and airports.
 */
public final class TerrainAreas {

    private TerrainAreas() {
    }

    /** Area types that exist in {@link KohdeluokkaAlue#SOURCE_LAYERS}, in drawing order. */
    private static final List<Function<String, LayerDefinition>> PER_SOURCE_LAYER = List.of(
            Varvikko::new,
            Soistuma::new,
            Suo::new,
            Avosuo::new,
            Taytemaa::new,
            Maatalousmaa::new,
            Puisto::new,
            UrheiluJaVirkistysalue::new,
            Hietikko::new,
            Louhos::new,
            Kallioalue::new,
            Kivikko::new,
            Avoinmetsamaa::new,
            Vesijatto::new);

    /**
     * @return the layers from the bottom up
     */
    public static List<LayerDefinition> create() {
        List<LayerDefinition> layers = new ArrayList<>();
        PER_SOURCE_LAYER.forEach(type -> KohdeluokkaAlue.SOURCE_LAYERS.forEach(sl -> layers.add(type.apply(sl))));
        layers.add(new Lentokenttaalue());
        layers.add(new Autoliikennealue());
        // the generalized contours of the small zoom levels above the areas, otherwise marshes hide them
        layers.addAll(YleistettyKorkeuskayra.create());
        return layers;
    }
}
