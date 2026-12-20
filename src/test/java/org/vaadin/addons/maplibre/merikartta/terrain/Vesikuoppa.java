package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.SymbolPaint;
import org.vaadin.addons.maplibre.merikartta.layers.MmlFonts;

/**
 * Water hole (vesikuoppa) as a blue {@code V}.
 */
public class Vesikuoppa extends TerrainSymbolLayer {

    public Vesikuoppa() {
        super("mk-vesikuoppa", MmlSourceLayers.MAASTO_PISTE, 13);
        setFilter(Kohdeluokka.in(Kohdeluokka.VESIKUOPPA));
        setLayout(new SymbolLayout() {{
            setTextField("V");
            setTextFont(MmlFonts.LIBERATION_SANS);
            setTextAllowOverlap(true);
        }});
        setPaint(new SymbolPaint() {{
            setTextColor(HexColor.of("#3C98CA"));
        }});
    }
}
