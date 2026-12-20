package org.vaadin.addons.maplibre.merikartta;

import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.vaadin.addons.maplibre.MapLibre;

/**
 * Settings of the nautical chart: toggles for the speed limit areas and for the feature
 * inspector.
 */
class MapSettings extends VerticalLayout {

    private final Checkbox inspector = new Checkbox("Inspector: klikkaus näyttää kohteen tiedot");

    MapSettings(MapLibre map, InspectorDialog inspectorDialog) {
        setPadding(false);
        setSpacing(false);
        add(new LayerToggle(map, "Nopeusrajoitusalueet", "nopeusrajoitus"), inspector);
        inspector.addValueChangeListener(e -> {
            if (!e.getValue()) {
                inspectorDialog.close();
            }
        });
    }

    boolean isInspectorEnabled() {
        return inspector.getValue();
    }

    /** Shows or hides all map layers whose id starts with the given prefix. */
    private static class LayerToggle extends Checkbox {
        LayerToggle(MapLibre map, String label, String layerIdPrefix) {
            super(label, true);
            addValueChangeListener(e -> map.setLayersVisibleByPrefix(layerIdPrefix, e.getValue()));
        }
    }
}
