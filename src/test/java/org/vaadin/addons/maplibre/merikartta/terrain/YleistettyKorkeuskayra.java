package org.vaadin.addons.maplibre.merikartta.terrain;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.LineLayout;
import org.vaadin.addons.maplibre.LinePaint;
import org.vaadin.addons.maplibre.dto.LineLayerDefinition;
import org.vaadin.addons.maplibre.dto.expressions.All;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Expression;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.Interpolate;
import org.vaadin.addons.maplibre.dto.expressions.Modulo;
import org.vaadin.addons.maplibre.dto.expressions.Not;
import java.util.List;

/**
 * Generalized contour lines ({@link KorkeusSource}) on the small zoom levels, up to
 * {@link TerrainStyle#KAYRA_ZOOM} where the contours of the topographic database tiles take over.
 * Drawn above the terrain areas, otherwise the marshes would hide them.
 */
public class YleistettyKorkeuskayra extends LineLayerDefinition {

    static final RgbColor BROWN = new RgbColor(164, 50, 50);

    /** Every hundred meters: the main contour, thicker and labeled ({@link YleistettyKorkeuskayraNimio}). */
    static final Expression SATAMETRI = divisibleBy(100);

    private YleistettyKorkeuskayra(String id, int minZoom, Expression filter, Interpolate width) {
        super(id);
        setSource(KorkeusSource.ID);
        setSourceLayer(KorkeusSource.KORKEUSKAYRA);
        setMinZoom(minZoom);
        setMaxZoom(TerrainStyle.KAYRA_ZOOM);
        setFilter(filter);
        setLayout(new LineLayout() {{
            setLineJoin(LineJoin.round);
        }});
        setPaint(new LinePaint() {{
            setLineColor(BROWN);
            setLineOpacity(Interpolate.linear().zoomStops(7, 0.45, 11, 0.75));
            setLineWidth(width);
        }});
    }

    /**
     * @return the 100 m contours from zoom level 6, 50 m from 9 and 20 m from 11
     */
    public static List<YleistettyKorkeuskayra> create() {
        return List.of(
                new YleistettyKorkeuskayra("mk-korkeuskayra-100m", 6, SATAMETRI,
                        Interpolate.linear().zoomStops(7, 0.5, 12, 1.3)),
                new YleistettyKorkeuskayra("mk-korkeuskayra-50m", 9, new All(divisibleBy(50), new Not(SATAMETRI)),
                        Interpolate.linear().zoomStops(9, 0.35, 12, 0.7)),
                new YleistettyKorkeuskayra("mk-korkeuskayra-20m", 11, new All(divisibleBy(20), new Not(SATAMETRI)),
                        Interpolate.linear().zoomStops(11, 0.4, 12, 0.7)));
    }

    static Expression divisibleBy(int meters) {
        return new EqualTo(new Modulo(new Get("korkeus"), meters), 0);
    }
}
