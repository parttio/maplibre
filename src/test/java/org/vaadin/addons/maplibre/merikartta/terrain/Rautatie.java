package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.NamedColor;
import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.Coalesce;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Expression;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Not;

/**
 * Railways: a black line with white dashes (a casing and a dashed fill layer), in tunnels a thin
 * dashed line. On zoom level 14 {@code tasosijainti} -1 means in a tunnel, on the generalized zoom
 * levels the property is missing.
 */
public class Rautatie extends TerrainLineLayer {

    /** The layers a railway is drawn with, from the bottom up. */
    public enum Osa {
        TUNNELI, REUNA, TAYTTO
    }

    public Rautatie(Osa osa) {
        super("mk-rautatie-" + osa.name().toLowerCase(), MmlSourceLayers.LIIKENNE, TerrainStyle.TERRAIN_ZOOM);
        Expression tunnelissa = new EqualTo(new Coalesce(new Get("tasosijainti"), 0), -1);
        Expression rautatie = Kohdeluokka.in(Kohdeluokka.RAUTATIET);
        setFilter(new All(rautatie, osa == Osa.TUNNELI ? tunnelissa : new Not(tunnelissa)));
        setPaint(new LinePaint() {{
            switch (osa) {
                case TUNNELI -> {
                    setLineColor(new RgbColor(14, 14, 14));
                    setLineOpacity(0.6);
                    setLineDasharray(3, 2);
                    setLineWidth(RoadWidth.of(6, 0.6, 20, 6));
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
