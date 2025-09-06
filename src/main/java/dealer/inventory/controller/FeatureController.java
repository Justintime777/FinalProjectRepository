package dealer.inventory.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import dealer.inventory.controller.model.FeatureData;
import dealer.inventory.service.FeatureService;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/dealer_inventory/features")
@Slf4j
public class FeatureController {

    @Autowired
    private FeatureService featureService;

   
	/*
	 * @PostMapping tells Spring to handle this method with HTTP POST requests.
	 * This is used to create the feature and is logged with log.info.
	 * @ResponseStatus with the Created status will prompt that the feature was created.
	 * @RequestBody takes the creation request and puts it in FeatureData which is later returned.
	 */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FeatureData createFeature(@RequestBody FeatureData featureData) {
        log.info("Creating feature: {}", featureData);
        return featureService.saveFeature(featureData);
    }

  
    /*
	 * @GetMapping will get a list of all the features.
	 */
    @GetMapping
    public List<FeatureData> getAllFeatures() {
        log.info("Getting all features");
        return featureService.getAllFeatures();
    }

 
    /*
	 * This method uses @GetMapping as well but specifies "/{id}" as it obtains the data from the ID number.
	 * @PathVariable will take the ID and assign it to the method.
	 */
    @GetMapping("/{id}")
    public FeatureData getFeatureById(@PathVariable Long id) {
        log.info("Getting feature id: {}", id);
        return featureService.getFeatureById(id);
    }

	/*
	 * @PutMapping is used to update the specified entity. It does this through the specified ID. 
	 */
    @PutMapping("/{id}")
    public FeatureData updateFeature(@PathVariable Long id, @RequestBody FeatureData featureData) {
        log.info("Updating feature id: {}", id);
        return featureService.updateFeature(id, featureData);
    }

    /*
     * @DeleteMapping will delete the specified entity
     */
    @DeleteMapping("/{id}")
    public Map<String, String> deleteFeature(@PathVariable Long id) {
        log.info("Deleting feature id: {}", id);
        featureService.deleteFeature(id);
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
