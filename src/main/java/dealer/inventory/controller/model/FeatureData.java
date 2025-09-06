package dealer.inventory.controller.model;

import dealer.inventory.entity.Feature;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class FeatureData {

    /*
     * This class defines its own fields that mirror those in the Feature entity.
     * In the constructor, the values from the entity are copied into the DTO fields.
     * Then the toFeature() method copies the values back into a new entity.
     */
    private Long featureId;
    private String name;
    private String description;

    public FeatureData(Feature feature) {
        this.featureId = feature.getFeatureId();
        this.name = feature.getName();
        this.description = feature.getDescription();
    }

    public Feature toFeature() {
        Feature feature = new Feature();
        feature.setFeatureId(featureId);
        feature.setName(name);
        feature.setDescription(description);
        return feature;
    }
}
