package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.SymbolPaint;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.merikartta.layers.MmlFonts;

/**
 * Reeds (kaislikko) as a gray text symbol of a backslash, a bar and a slash, growing quickly with the zoom level.
 */
public class Kaislikko extends TerrainSymbolLayer {

    public Kaislikko() {
        super("mk-kaislikko", MmlSourceLayers.MAASTO_PISTE, TerrainStyle.TERRAIN_ZOOM);
        setFilter(Kohdeluokka.in(Kohdeluokka.KAISLIKKO));
        setLayout(new SymbolLayout() {{
            setTextField("\\|/");
            setTextFont(MmlFonts.LIBERATION_SANS);
            setTextSize(Interpolate.linear().zoomStops(11, 1, 20, 40));
        }});
        setPaint(new SymbolPaint() {{
            setTextColor(HexColor.of("#666666"));
        }});
    }
}
