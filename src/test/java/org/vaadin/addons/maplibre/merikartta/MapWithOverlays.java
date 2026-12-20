package org.vaadin.addons.maplibre.merikartta;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.dom.Style;
import org.vaadin.addons.maplibre.MapLibre;

/**
 * A full size map with components floating on top of it. The overlays position themselves
 * absolutely within this container.
 */
class MapWithOverlays extends Div {

    MapWithOverlays(MapLibre map, Component... overlays) {
        setSizeFull();
        getStyle().setPosition(Style.Position.RELATIVE);
        map.setSizeFull();
        add(map);
        add(overlays);
    }
}
