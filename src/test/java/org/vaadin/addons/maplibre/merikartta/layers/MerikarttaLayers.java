package org.vaadin.addons.maplibre.merikartta.layers;

import org.vaadin.addons.maplibre.MapLibre;
import org.vaadin.addons.maplibre.dto.LayerDefinition;

import java.util.List;

/**
 * The whole nautical chart (merikartta) layer set, in drawing order from the bottom up: depth
 * and fairway areas, speed limits, contours, leading lines, labels, soundings, rocks and finally
 * the aids to navigation.
 * <p>
 * The layers read the {@link MeriSource} (and the rocks the {@code taustakartta} source of MML's
 * base map), so the source and the sprites ({@link MeriSprite}) must be added to the map first.
 */
public class MerikarttaLayers {

    private final List<LayerDefinition> layers = List.of(
            new SyvyysalueSyva(),
            new SyvyysalueMatala(),
            new Vaylaalue(),
            new Nopeusrajoitus(),
            new NopeusrajoitusReuna(),
            new Syvyyskayra(),
            new SyvyyskayraApu(),
            new Johtolinja(),
            new Navigointilinja(),
            new JohtolinjaSuunta(),
            new SyvyyskayraNimioPaakayra(),
            new SyvyyskayraNimioApu(),
            new NopeusrajoitusNimio(),
            new Luotaus(),
            new VesikiviVedenalainen(),
            new VesikiviVesirajassa(),
            new VesikiviVedenpaallinen(),
            new TurvalaiteMuut(),
            new TurvalaiteLateraali(),
            new TurvalaiteKardinaaliIta(),
            new TurvalaiteKardinaaliLansi(),
            new TurvalaiteKardinaaliPohjoinen(),
            new TurvalaiteKardinaaliEtela(),
            new TurvalaiteKummeli(),
            new TurvalaiteLinjamerkki());

    public List<LayerDefinition> getLayers() {
        return layers;
    }

    /**
     * Adds all the layers to the map, in order, below the given existing layer.
     *
     * @param map           the map
     * @param beforeLayerId the id of the layer the nautical layers are placed below, e.g. the
     *                      place name labels of the base map
     */
    public void addTo(MapLibre map, String beforeLayerId) {
        layers.forEach(layer -> map.addSourceLayer(layer, beforeLayerId));
    }
}
