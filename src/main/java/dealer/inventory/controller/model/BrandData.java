package dealer.inventory.controller.model;

import dealer.inventory.entity.Brand;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BrandData {

    /*
     * This class defines its own fields that mirror those in the Brand entity.
     * In the constructor, the values from the entity are copied into the DTO fields.
     * Then the toBrand() method copies the values back into a new entity.
     */
    private Long brandId;
    private String name;

    public BrandData(Brand brand) {
        this.brandId = brand.getBrandId();
        this.name = brand.getName();
    }

    public Brand toBrand() {
        Brand brand = new Brand();
        brand.setBrandId(brandId);
        brand.setName(name);
        return brand;
    }
}
