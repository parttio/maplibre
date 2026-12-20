package org.vaadin.addons.maplibre.merikartta;

import com.vaadin.flow.component.details.Details;
import org.vaadin.addons.maplibre.RenderedFeature;

/**
 * One rendered feature in the inspector: the layer and source as the summary, the feature's
 * properties as the content.
 */
class FeatureDetails extends Details {

    FeatureDetails(RenderedFeature feature) {
        super(feature.layerId() + " · " + feature.source() + "/" + feature.sourceLayer(),
                new FeatureProperties(feature.properties()));
    }
}
