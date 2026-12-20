package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import in.virit.color.NamedColor;
import org.vaadin.addons.maplibre.FillPaint;
import org.vaadin.addons.maplibre.dto.expressions.Divide;
import org.vaadin.addons.maplibre.dto.expressions.Floor;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Match;
import java.util.List;

/**
 * Buildings (rakennus) colored by the use: residential black-gray, commercial, public and
 * industrial light gray, holiday homes green. The feature class code divided by ten tells the
 * use (4221x residential, 4222x commercial and public, 4223x holiday, 4224x industrial).
 */
public class Rakennus extends TerrainFillLayer {

    public Rakennus() {
        super("mk-rakennus", MmlSourceLayers.RAKENNUS, TerrainStyle.TERRAIN_ZOOM);
        setPaint(new FillPaint() {{
            setFillColor(new Match(new Floor(new Divide(new Get("kohdeluokka"), 10)))
                    .whenAny(List.of(4222, 4224), HexColor.of("#aaaaaa"))
                    .when(4223, HexColor.of("#3fd47a"))
                    .otherwise(HexColor.of("#333333")));
            setFillOutlineColor(NamedColor.BLACK);
        }});
    }
}
