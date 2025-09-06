package dealer.inventory.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import dealer.inventory.controller.model.LocationData;
import dealer.inventory.service.DealerService;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;


/*
 * @RestController marks this class as a REST controller, it can handle
 * HTTP requests and returns JSON as responses.
 * @RequestMapping sets the base URL path for all end points in this controller. 
 * Each method adds to this base path.
 * @Slf4j enables logging inside this class using the log object
 * (log.info()) without having to manually create a logger.
 * The @Autowired makes spring automatically inject the corresponding instance of the DealerService.
 */
@RestController
@RequestMapping("/dealer_inventory")
@Slf4j
public class DealerController {
	
	
	@Autowired
	private DealerService dealerService;
	
	
	
	/*
	 * @PostMapping tells Spring to handle this method with HTTP POST requests.
	 * This is used to create the location and is logged with log.info.
	 * @ResponseStatus with the Created status will prompt that the location was created.
	 * @RequestBody takes the creation request and puts it in LocationData which is later returned.
	 */
	@PostMapping("/locations")
	@ResponseStatus(code = HttpStatus.CREATED)
	public LocationData createLocation(@RequestBody LocationData locationData) {
		log.info("Creating location {}", locationData);
		
		
		return dealerService.saveLocation(locationData);
	}
	
	/*
	 * @GetMapping will get a list of all the Locations.
	 */
	@GetMapping("/locations")
	public List<LocationData> getAllLocations(){
		log.info("Getting all locations");
		
		return dealerService.getAllLocations();
	}
	
	/*
	 * This method uses @GetMapping as well but specifies "/{id}" as it obtains the data from the ID number.
	 * @PathVariable will take the ID and assign it to the method.
	 */
	@GetMapping("/locations/{id}")
	public LocationData getLocationById(@PathVariable Long id) {
		log.info("Getting location id: {}", id);
		return dealerService.getLocationById(id);
	}
	
	/*
	 * @PutMapping is used to update the specified entity. It does this through the specified ID. 
	 */
	@PutMapping("/locations/{id}")
	public LocationData updateLocation(@PathVariable Long id, @RequestBody LocationData locationData) {
		log.info("Updating location id: {}", id);
		return dealerService.updateLocation(id, locationData);
		
	}
	
	
	/*
     * @DeleteMapping will delete the specified entity
     */
	@DeleteMapping("/locations/{id}")
	public Map<String, String> deleteLocation(@PathVariable Long id) {
	    log.info("Deleting location id: {}", id);
	    dealerService.deleteLocation(id);
	    return Map.of("status", "deleted");
	}
	
	/*
	 * Handles not found exceptions when an ID doesn't exist.
	 */
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> handleNotFound(EntityNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
