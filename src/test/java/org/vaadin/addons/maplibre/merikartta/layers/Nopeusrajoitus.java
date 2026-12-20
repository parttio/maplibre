package org.vaadin.addons.maplibre.merikartta.layers;

import in.virit.color.RgbColor;
import org.vaadin.addons.maplibre.FillPaint;

/**
 * Speed limit areas (Väylävirasto) in a subdued violet. The layer id prefix {@link #ID_PREFIX}
 * is shared by the dashed edge and the speed labels, so that the whole set can be toggled with it.
 */
public class Nopeusrajoitus extends MeriSourceFillLayer {

    public static final String ID_PREFIX = "nopeusrajoitus";

    public static final String SOURCE_LAYER = "nopeusrajoitus";

    public Nopeusrajoitus() {
        super(ID_PREFIX, SOURCE_LAYER, 9);
        setPaint(new FillPaint(new RgbColor(150, 90, 200, 0.10)));
    }
}
