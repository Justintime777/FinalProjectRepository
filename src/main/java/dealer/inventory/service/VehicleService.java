package dealer.inventory.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import dealer.inventory.controller.model.VehicleData;
import dealer.inventory.dao.BrandDao;
import dealer.inventory.dao.FeatureDao;
import dealer.inventory.dao.LocationDao;
import dealer.inventory.dao.VehicleDao;
import dealer.inventory.entity.Brand;
import dealer.inventory.entity.Feature;
import dealer.inventory.entity.Location;
import dealer.inventory.entity.Vehicle;
import jakarta.persistence.EntityNotFoundException;


/*The @Service makes this class a service component
 * The @Autowired makes spring automatically inject the corresponding instance of the dao
 */

@Service
public class VehicleService {
	
	@Autowired
	private LocationDao locationDao;

    @Autowired
    private VehicleDao vehicleDao;
    
    @Autowired
    private BrandDao brandDao;

    @Autowired
    private FeatureDao featureDao;

    
    /*
     * This method saves a new vehicle.
     * The @Transactional ensures the operation is rolled back if it fails.
     * It converts the incoming VehicleData into an entity,
     * saves it in the database, and returns the saved result.
     * The brand and features handling ensures the database avoids detached entities.
     */
    @Transactional
    public VehicleData saveVehicle(VehicleData vehicleData) {
        Vehicle vehicle = vehicleData.toVehicle();

      
        if (vehicleData.getLocationId() != null) {
            Location location = locationDao.findById(vehicleData.getLocationId())
                .orElseThrow(() -> new EntityNotFoundException(
                    "Location not found with id " + vehicleData.getLocationId()));
            vehicle.setLocation(location);
        }

 
        if (vehicleData.getBrand() != null && vehicleData.getBrand().getBrandId() != null) {
            Brand brand = brandDao.findById(vehicleData.getBrand().getBrandId())
                .orElseThrow(() -> new EntityNotFoundException(
                    "Brand not found with id " + vehicleData.getBrand().getBrandId()));
            vehicle.setBrand(brand);
        }

        if (vehicleData.getFeatures() != null) {
            vehicle.getFeatures().clear();
            vehicleData.getFeatures().forEach(f -> {
                Feature feature = featureDao.findById(f.getFeatureId())
                        .orElseThrow(() -> new EntityNotFoundException(
                            "Feature not found with id " + f.getFeatureId()));
                vehicle.getFeatures().add(feature);
            });
        }

        Vehicle saved = vehicleDao.save(vehicle);
        return new VehicleData(saved); 
    }
    /*
     * This method isn't supposed to update anything so it is set to read only to keep things cleaner.
     * It start by finding all vehicles in the database, converting them with .map, and finally returns the list.
     */
    @Transactional(readOnly = true)
    public List<VehicleData> getAllVehicles() {
        return vehicleDao.findAll().stream()
                .map(VehicleData::new)
                .collect(Collectors.toList());
    }

    /*
     * This method is similar to the one above it, but gets only a single vehicle by its ID.
     * It will throw and exception if the ID specified is not found, so that it handles the error correctly.
     */
    @Transactional(readOnly = true)
    public VehicleData getVehicleById(Long id) {
        Vehicle vehicle = vehicleDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicle not found with id " + id));
        return new VehicleData(vehicle);
    }

    /*
     * The following method updates vehicle details.
     * It first finds the vehicle by ID (throws an error if not found), 
     * then updates each field with the new values.
     * The first if-statement ensures that if the brand is not included, it will be ignored.
     * For features, it clears the old ones and adds the new set provided.
     * The brand and features handling ensures the database avoids detached entities.
     */
    @Transactional
    public VehicleData updateVehicle(Long id, VehicleData vehicleData) {
        Vehicle vehicle = vehicleDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicle not found with id " + id));

        vehicle.setModel(vehicleData.getModel());
        vehicle.setVehicle_year(vehicleData.getVehicle_year());
        vehicle.setPrice(vehicleData.getPrice());
        vehicle.setCondition(vehicleData.getCondition());
        if (vehicleData.getBrand() != null) {
            vehicle.setBrand(vehicleData.getBrand().toBrand());
        }
        
        if (vehicleData.getLocationId() != null) {
            Location location = locationDao.findById(vehicleData.getLocationId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Location not found with id " + vehicleData.getLocationId()));
            vehicle.setLocation(location);
        }
      
        if (vehicleData.getBrand() != null && vehicleData.getBrand().getBrandId() != null) {
            vehicle.setBrand(brandDao.findById(vehicleData.getBrand().getBrandId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Brand not found with id " + vehicleData.getBrand().getBrandId())));
        }

      
        vehicle.getFeatures().clear();
        if (vehicleData.getFeatures() != null) {
            vehicleData.getFeatures().forEach(f -> {
                Feature feature = featureDao.findById(f.getFeatureId())
                        .orElseThrow(() -> new EntityNotFoundException(
                                "Feature not found with id " + f.getFeatureId()));
                vehicle.getFeatures().add(feature);
            });
        }

        Vehicle updated = vehicleDao.save(vehicle);
        return new VehicleData(updated);
    }

    /*
     * The following method is used to delete the specified vehicle found by the ID
     */
    @Transactional
    public void deleteVehicle(Long id) {
        Vehicle vehicle = vehicleDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicle not found with id " + id));
        vehicleDao.delete(vehicle);
    }
}
