package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.NamedColor;
import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.SymbolPaint;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.dto.expressions.Subtract;
import org.vaadin.addons.maplibre.merikartta.layers.MmlFonts;

/**
 * The markers of the power lines: a {@code Z} whose horizontal bars are along the line, the line
 * goes through the middle of the marker. The direction of the feature points perpendicular to the
 * line, so the text is rotated 90 degrees from it.
 */
public class Sahkolinjansymboli extends TerrainSymbolLayer {

    public Sahkolinjansymboli() {
        super("mk-sahkolinjansymboli", MmlSourceLayers.SYMBOLI, TerrainStyle.TERRAIN_ZOOM);
        setFilter(Kohdeluokka.in(Kohdeluokka.SAHKOLINJAN_SYMBOLI_22394, Kohdeluokka.SAHKOLINJAN_SYMBOLI_22395));
        setLayout(new SymbolLayout() {{
            setTextField("Z");
            setTextFont(MmlFonts.LIBERATION_SANS);
            setTextAllowOverlap(true);
            setTextSize(Interpolate.linear().zoomStops(12, 9, 17, 24));
            setTextRotationAlignment(TextRotationAlignment.map);
            setTextKeepUpright(false);
            setTextRotate(new Subtract(Suunta.clockwiseDegrees(), 90));
        }});
        setPaint(new SymbolPaint() {{
            setTextHaloColor(NamedColor.WHITE);
            setTextHaloWidth(1);
        }});
    }
}
