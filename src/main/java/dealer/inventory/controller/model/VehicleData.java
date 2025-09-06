package dealer.inventory.controller.model;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import dealer.inventory.entity.Vehicle;
import dealer.inventory.entity.Vehicle.Condition;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class VehicleData {

    /*
     * This class defines its own fields that mirror those in the Vehicle entity.
     * In the constructor, the values from the entity are copied into the DTO fields.
     * Then the toVehicle() method copies the values back into a new entity.
     */
    private Long vehicleId;
    private String model;
    private int vehicle_year;
    private BigDecimal price;
    private Condition condition;
    private Long locationId;
    private BrandData brand;
    private Set<FeatureData> features = new HashSet<>();

    public VehicleData(Vehicle vehicle) {
        this.vehicleId = vehicle.getVehicleId();
        this.model = vehicle.getModel();
        this.vehicle_year = vehicle.getVehicle_year();
        this.price = vehicle.getPrice();
        this.condition = vehicle.getCondition();

        if (vehicle.getBrand() != null) {
            this.brand = new BrandData(vehicle.getBrand());
        }

        for (var feature : vehicle.getFeatures()) {
            this.features.add(new FeatureData(feature));
        }

        if (vehicle.getLocation() != null) {
            this.locationId = vehicle.getLocation().getLocationId();
        }
    }

    public Vehicle toVehicle() {
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleId(vehicleId);
        vehicle.setModel(model);
        vehicle.setVehicle_year(vehicle_year);
        vehicle.setPrice(price);
        vehicle.setCondition(condition);

        if (brand != null) {
            vehicle.setBrand(brand.toBrand());
        }

        for (FeatureData featureData : features) {
            vehicle.getFeatures().add(featureData.toFeature());
        }

        return vehicle;
    }
}
