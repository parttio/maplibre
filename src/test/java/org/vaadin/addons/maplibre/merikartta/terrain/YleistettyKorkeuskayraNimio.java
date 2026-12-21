package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.dto.SymbolLayerDefinition;
import org.vaadin.addons.maplibre.dto.SymbolLayout;
import org.vaadin.addons.maplibre.dto.SymbolPaint;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.GeometryType;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Has;
import org.vaadin.addons.maplibre.dto.expressions.ToStringExpression;
import org.vaadin.addons.maplibre.merikartta.layers.MmlFonts;

/**
 * The labels of the 100 m contours below zoom level 14 ({@link KorkeuskayraNimio} from there on):
 * from the generalized contours ({@link KorkeusSource}) up to {@link TerrainStyle#KAYRA_ZOOM},
 * then from the topographic database tiles, whose zoom levels 12-13 have the elevation in meters.
 */
public class YleistettyKorkeuskayraNimio extends SymbolLayerDefinition {

    private YleistettyKorkeuskayraNimio(String id, String source, String sourceLayer, int minZoom, int maxZoom) {
        super(id);
        setSource(source);
        setSourceLayer(sourceLayer);
        setMinZoom(minZoom);
        setMaxZoom(maxZoom);
        setLayout(new SymbolLayout() {{
            setSymbolPlacement(SymbolPlacement.line);
            setSymbolSpacing(400);
            setTextField(new ToStringExpression(new Get("korkeus")));
            setTextFont(MmlFonts.LIBERATION_SANS);
            setTextSize(11);
            setTextMaxAngle(30);
        }});
        setPaint(new SymbolPaint() {{
            setTextColor(YleistettyKorkeuskayra.BROWN);
            setTextHaloColor(new RgbColor(255, 255, 255, 0.7));
            setTextHaloWidth(1.5);
        }});
    }

    /** @return the labels of the generalized contours, zoom levels 9-11 */
    public static YleistettyKorkeuskayraNimio generalized() {
        var layer = new YleistettyKorkeuskayraNimio("mk-korkeuskayra-nimio-100m", KorkeusSource.ID,
                KorkeusSource.KORKEUSKAYRA, 9, TerrainStyle.KAYRA_ZOOM);
        layer.setFilter(YleistettyKorkeuskayra.SATAMETRI);
        return layer;
    }

    /** @return the labels of the contours of the topographic database tiles, zoom levels 12-13 */
    public static YleistettyKorkeuskayraNimio mtk() {
        var layer = new YleistettyKorkeuskayraNimio("mk-korkeuskayra-nimio-100m-mml", MtkSource.ID,
                MmlSourceLayers.KORKEUS, TerrainStyle.KAYRA_ZOOM, 14);
        layer.setFilter(new All(new EqualTo(new GeometryType(), "LineString"), new Has("korkeus"),
                YleistettyKorkeuskayra.SATAMETRI));
        return layer;
    }
}
