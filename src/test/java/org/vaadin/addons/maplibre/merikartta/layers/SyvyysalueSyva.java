package org.vaadin.addons.maplibre.merikartta.layers;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.FillPaint;
import org.vaadin.addons.maplibre.dto.expressions.Coalesce;
import org.vaadin.addons.maplibre.dto.expressions.Get;
import org.vaadin.addons.maplibre.dto.expressions.GreaterThanOrEqualTo;

/**
 * Deep water, at least 20 m, in white. The depth areas have the shallower limit of the depth
 * range in {@code drval1}; the areas in between (0-20 m) show the turquoise of the base map.
 */
public class SyvyysalueSyva extends MeriSourceFillLayer {

    private static final int SYVA_VESI_ALKAA_METREISSA = 20;

    public SyvyysalueSyva() {
        super("syvyysalue-syva", "syvyysalue", 11);
        setFilter(new GreaterThanOrEqualTo(new Coalesce(new Get("drval1"), -1), SYVA_VESI_ALKAA_METREISSA));
        setPaint(new FillPaint(HexColor.of("#ffffff")));
    }
}
