package org.vaadin.addons.maplibre.merikartta;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.icon.VaadinIcon;
import org.vaadin.addons.maplibre.RenderedFeature;

import java.util.List;

/**
 * A non-modal, draggable dialog listing the features under a map click. It opens at the right
 * edge of the window so that it does not cover the clicked spot.
 */
class InspectorDialog extends Dialog {

    InspectorDialog() {
        setModal(false);
        setDraggable(true);
        setResizable(true);
        setWidth("360px");
        setMaxHeight("70vh");
        setTop("60px");
        setLeft("calc(100vw - 400px)");
        getHeader().add(new CloseButton());
    }

    void showFeatures(List<RenderedFeature> features) {
        removeAll();
        setHeaderTitle(features.isEmpty() ? "Ei kohteita" : "Kohteet (" + features.size() + ")");
        features.stream().map(FeatureDetails::new).forEach(this::add);
        // the topmost feature is usually the interesting one
        getChildren().findFirst().ifPresent(first -> ((FeatureDetails) first).setOpened(true));
        open();
    }

    private class CloseButton extends Button {
        CloseButton() {
            super(VaadinIcon.CLOSE_SMALL.create(), e -> close());
            addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
            setAriaLabel("Sulje");
        }
    }
}
