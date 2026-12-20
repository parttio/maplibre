package org.vaadin.addons.maplibre.merikartta.layers;

import in.virit.color.HexColor;
import org.vaadin.addons.maplibre.FillPaint;
import org.vaadin.addons.maplibre.dto.expressions.Coalesce;
import org.vaadin.addons.maplibre.dto.expressions.EqualTo;
import org.vaadin.addons.maplibre.dto.expressions.Get;

/**
 * Shallows starting from 0 m, in translucent light turquoise.
 */
public class SyvyysalueMatala extends MeriSourceFillLayer {

    public SyvyysalueMatala() {
        super("syvyysalue-matala", "syvyysalue", 11);
        setFilter(new EqualTo(new Coalesce(new Get("drval1"), -1), 0));
        setPaint(new FillPaint(HexColor.of("#3febff66")));
    }
}
