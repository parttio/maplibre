package org.vaadin.addons.maplibre.merikartta;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.dom.Style;
import org.vaadin.firitin.components.popover.PopoverButton;

/**
 * A cog button floating on the top left corner of the map, opening the given settings in a
 * popover. Place it in a {@link MapWithOverlays}.
 */
class FloatingSettingsButton extends PopoverButton {

    FloatingSettingsButton(Component settings) {
        super(() -> settings);
        setIcon(VaadinIcon.COG.create());
        setTooltipText("Karttatasot ja työkalut");
        getStyle()
                .setPosition(Style.Position.ABSOLUTE)
                .setTop("10px")
                .setLeft("10px")
                .setZIndex(1)
                .setBackground("white")
                .setBoxShadow("0 1px 4px rgba(0, 0, 0, 0.3)");
    }
}
