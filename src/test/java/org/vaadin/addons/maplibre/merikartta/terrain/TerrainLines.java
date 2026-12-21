package org.vaadin.addons.maplibre.merikartta.terrain;

import org.vaadin.addons.maplibre.dto.LayerDefinition;
import java.util.ArrayList;
import java.util.List;

/**
 * The terrain line and symbol layers, drawn above the water areas of the background map (but
 * below the place names): edges, streams, contours, roads, railways, buildings, power lines and the point
 * symbols.
 */
public final class TerrainLines {

    private TerrainLines() {
    }

    /**
     * @return the layers from the bottom up
     */
    public static List<LayerDefinition> create() {
        List<LayerDefinition> layers = new ArrayList<>(List.of(
                new MaastokuvionReuna(),
                new ErityisalueenReuna(),
                new Virtavesikapea(),
                new Korkeuskayra(),
                new Apukayra(),
                new Jyrkanne(),
                new Ajotie(),
                new Ajopolku(),
                new Kevytliikenne(),
                new Polku()));
        // the casings of all the road classes first, then the fills on top of them
        for (Tieluokka luokka : Tieluokka.values()) {
            layers.add(new TieReuna(luokka));
            if (luokka.hasSmallVariant()) {
                layers.add(new TieReuna(luokka, true));
            }
        }
        for (Tieluokka luokka : Tieluokka.values()) {
            layers.add(new TieTaytto(luokka));
            if (luokka.hasSmallVariant()) {
                layers.add(new TieTaytto(luokka, true));
            }
        }
        for (Rautatie.Osa osa : Rautatie.Osa.values()) {
            layers.add(new Rautatie(osa));
        }
        layers.addAll(List.of(
                new Pistolaituri(),
                new Rakennus(),
                new Sahkolinja(),
                new PylvasMuuntaja(),
                new Sahkolinjansymboli(),
                new Kivi(),
                new Kalliosymboli(),
                new Kaislikko(),
                new Vesikuoppa(),
                new Harvalouhikko(),
                new MetsamaanKasvillisuus(),
                new Karttasymboli(),
                new Lahde(),
                new Virtausnuoli(),
                YleistettyKorkeuskayraNimio.generalized(),
                YleistettyKorkeuskayraNimio.mtk(),
                new KorkeuskayraNimio()));
        return layers;
    }
}
