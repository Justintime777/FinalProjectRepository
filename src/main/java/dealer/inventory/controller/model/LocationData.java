package dealer.inventory.controller.model;

import java.util.HashSet;
import java.util.Set;

import dealer.inventory.entity.Location;
import dealer.inventory.entity.Vehicle;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/*
 * @Getter and @Setter will generate getters and setters for all fields.
 * @NoArgsConstructor automatically generates a constructor with no parameters,
 * which is necessary for entities in JPA.
 */
@Getter
@Setter
@NoArgsConstructor
public class LocationData {

    /*
     * This class defines its own fields that mirror those in the Location entity.
     * In the constructor, the values from the entity are copied into the DTO fields.
     * Then the toLocation() method copies the values back into a new entity.
     */
    private Long locationId;
    private String dealerName;
    private String address;
    private String city;
    private String state_name;
    private Set<VehicleData> vehicles = new HashSet<>();

    public LocationData(Location location) {
        this.locationId = location.getLocationId();
        this.dealerName = location.getDealerName();
        this.address = location.getAddress();
        this.city = location.getCity();
        this.state_name = location.getState_name();

        for (Vehicle vehicle : location.getVehicles()) {
            this.vehicles.add(new VehicleData(vehicle));
        }
    }

    public Location toLocation() {
        Location location = new Location();
        location.setLocationId(locationId);
        location.setDealerName(dealerName);
        location.setAddress(address);
        location.setCity(city);
        location.setState_name(state_name);

        for (VehicleData vehicleData : vehicles) {
            location.getVehicles().add(vehicleData.toVehicle());
        }

        return location;
    }
}



