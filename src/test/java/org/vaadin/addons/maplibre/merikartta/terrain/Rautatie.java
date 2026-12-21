package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.NamedColor;
import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.Coalesce;
import org.vaadin.addons.maplibre.dto.expressions.Expression;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.LessThan;
import org.vaadin.addons.maplibre.dto.expressions.Not;

/**
 * Railways: a black line with white dashes (a casing and a dashed fill layer), underground a thin
 * gray dashed line. Underground means a negative {@code tasosijainti}: -11 in a tunnel, -1...-5 below
 * the surface (e.g. under a deck); 0 is on the surface and 1...5 on a bridge.
 */
public class Rautatie extends TerrainLineLayer {

    /** The layers a railway is drawn with, from the bottom up. */
    public enum Osa {
        TUNNELI, REUNA, TAYTTO
    }

    public Rautatie(Osa osa) {
        super("mk-rautatie-" + osa.name().toLowerCase(), MmlSourceLayers.LIIKENNE, TerrainStyle.TERRAIN_ZOOM);
        Expression tunnelissa = new LessThan(new Coalesce(new Get("tasosijainti"), 0), 0);
        Expression rautatie = Kohdeluokka.in(Kohdeluokka.RAUTATIET);
        setFilter(new All(rautatie, osa == Osa.TUNNELI ? tunnelissa : new Not(tunnelissa)));
        setPaint(new LinePaint() {{
            switch (osa) {
                case TUNNELI -> {
                    setLineColor(new RgbColor(110, 110, 110));
                    setLineDasharray(3, 2);
                    setLineWidth(RoadWidth.of(6, 1, 20, 8));
                }
                case REUNA -> {
                    setLineColor(new RgbColor(14, 14, 14));
                    setLineWidth(RoadWidth.of(6, 2, 20, 24));
                }
                case TAYTTO -> {
                    setLineColor(NamedColor.WHITE);
                    setLineDasharray(3, 3);
                    setLineWidth(RoadWidth.of(6, 1, 20, 14));
                }
            }
        }});
    }
}
