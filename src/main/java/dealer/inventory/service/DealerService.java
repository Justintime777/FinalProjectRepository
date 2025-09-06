package dealer.inventory.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import dealer.inventory.controller.model.LocationData;
import dealer.inventory.dao.LocationDao;
import dealer.inventory.entity.Location;
import jakarta.persistence.EntityNotFoundException;


/*The @Service makes this class a service component
 * The @Autowired makes spring automatically inject the corresponding instance of the dao
 */
@Service
public class DealerService {
	
	
	@Autowired
	private LocationDao locationDao;

	/*
	 * readOnly is set to false as modifications will be made
	 * The locationData.toLocation converts the data into the entity and the save line saves it.
     * It'll then return the saved content.
     */
	@Transactional(readOnly = false)
	public LocationData saveLocation(LocationData locationData) {
		Location location = locationData.toLocation();
		Location dbLocation = locationDao.save(location);
		return new LocationData(dbLocation);
	}

	 /*
     * This method isn't supposed to update anything so it is set to read only to keep things cleaner.
     * It start by finding all locations in the database, converting them with .map, and finally returns the list.
     */
	@Transactional(readOnly = true)
	public List<LocationData> getAllLocations() {
	return locationDao.findAll().stream()
			.map(LocationData::new)
			.collect(Collectors.toList());
	}

	/*
     * This method is similar to the one above it, but gets only a single location by its ID.
     * It will throw and exception if the ID specified is not found, so that it handles the error correctly.
     */
	@Transactional(readOnly = true)
	public LocationData getLocationById(Long id) {
		Location location = locationDao.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Location not found with id" + id));
		return new LocationData(location);
	}

	 /*
     * The following method is used to update Location details.
     * It will search for the Location ID like the method above it, then goes through each field 
     * in Location to update the changes.
     */
	@Transactional
	public LocationData updateLocation(Long id, LocationData locationData) {
        Location location = locationDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Location not found with id " + id));

        location.setDealerName(locationData.getDealerName());
        location.setAddress(locationData.getAddress());
        location.setCity(locationData.getCity());
        location.setState_name(locationData.getState_name());
        location.getVehicles().clear();
        locationData.getVehicles().forEach(v -> location.getVehicles().add(v.toVehicle()));

        Location updated = locationDao.save(location);
        return new LocationData(updated);
    
	}
	/*
     * The following method is used to delete the specified Location found by the ID
     */
	public void deleteLocation(Long id) {
        Location location = locationDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Location not found with id " + id));
        locationDao.delete(location);
    }

}
