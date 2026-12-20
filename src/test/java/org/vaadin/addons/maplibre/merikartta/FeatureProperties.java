package org.vaadin.addons.maplibre.merikartta;

import com.vaadin.flow.component.html.DescriptionList;

import java.util.Map;
import java.util.Set;

/**
 * The properties of a map feature as a compact two-column list: names on the left, values on
 * the right. Bookkeeping attributes of MML's data that are not interesting when inspecting
 * features are left out.
 */
class FeatureProperties extends DescriptionList {

    private static final Set<String> IGNORED =
            Set.of("mtk_id", "sijaintitarkkuus", "korkeustarkkuus", "aineistolahde", "alkupvm");

    FeatureProperties(Map<String, Object> properties) {
        getStyle()
                .setDisplay(com.vaadin.flow.dom.Style.Display.GRID)
                .set("grid-template-columns", "max-content 1fr")
                .set("column-gap", "var(--lumo-space-m)")
                .setMargin("0")
                .setFontSize("var(--lumo-font-size-s)");
        properties.forEach((name, value) -> {
            if (!IGNORED.contains(name)) {
                addProperty(name, value);
            }
        });
    }

    void addProperty(String name, Object value) {
        Description description = new Description(String.valueOf(value));
        description.getStyle().setMargin("0");
        add(new Term(name), description);
    }
}
