package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.FillPaint;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.GeometryType;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Match;
import java.util.List;

/**
 * Airport areas (lentokenttäalue) colored by the type of the area: runways red, grass and gravel
 * areas yellow. Polygons only, the same source layer contains airport lines too.
 */
public class Lentokenttaalue extends TerrainFillLayer {

    public Lentokenttaalue() {
        super("mk-lentokenttaalue", MmlSourceLayers.LIIKENNE, TerrainStyle.TERRAIN_ZOOM);
        setFilter(new All(new EqualTo(new GeometryType(), "Polygon"),
                Kohdeluokka.in(Kohdeluokka.LENTOKENTTA_32411, Kohdeluokka.LENTOKENTTA_32412,
                        Kohdeluokka.LENTOKENTTA_32413, Kohdeluokka.LENTOKENTTA_32414,
                        Kohdeluokka.LENTOKENTTA_32415, Kohdeluokka.LENTOKENTTA_32416,
                        Kohdeluokka.LENTOKENTTA_32417, Kohdeluokka.LENTOKENTTA_32418,
                        Kohdeluokka.LENTOKENTTA_32441, Kohdeluokka.LENTOKENTTA_32442)));
        setPaint(new FillPaint() {{
            setFillColor(new Match(new Get("kohdeluokka"))
                    .whenAny(List.of(Kohdeluokka.LENTOKENTTA_32411, Kohdeluokka.LENTOKENTTA_32412),
                            HexColor.of("#F26161"))
                    .whenAny(List.of(Kohdeluokka.LENTOKENTTA_32413, Kohdeluokka.LENTOKENTTA_32415,
                            Kohdeluokka.LENTOKENTTA_32416, Kohdeluokka.LENTOKENTTA_32441,
                            Kohdeluokka.LENTOKENTTA_32442), HexColor.of("#FFFF8C"))
                    .whenAny(List.of(Kohdeluokka.LENTOKENTTA_32414, Kohdeluokka.LENTOKENTTA_32417,
                            Kohdeluokka.LENTOKENTTA_32418), HexColor.of("#FFE680"))
                    .otherwise(HexColor.of("#D1CC41")));
        }});
    }
}
