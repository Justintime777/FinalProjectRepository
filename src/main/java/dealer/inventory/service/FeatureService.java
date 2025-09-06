package dealer.inventory.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.ExceptionHandler;

import dealer.inventory.controller.model.FeatureData;
import dealer.inventory.dao.FeatureDao;
import dealer.inventory.entity.Feature;
import jakarta.persistence.EntityNotFoundException;


/*The @Service makes this class a service component
 * The @Autowired makes spring automatically inject the corresponding instance of the dao
 */
@Service
public class FeatureService {

    @Autowired
    private FeatureDao featureDao;

    
    
    /*
     * This method saves a new feature.
     * The @Transactional ensures the operation is rolled back if it fails.
     * It converts the incoming FeatureData into an entity,
     * saves it in the database, and returns the saved result.
     * The brand and features handling ensures the database avoids detached entities.
     */
    @Transactional
    public FeatureData saveFeature(FeatureData featureData) {
        Feature feature = featureData.toFeature();
        return new FeatureData(featureDao.save(feature));
    }

    /*
	 * @GetMapping will get a list of all the features.
	 */
    @Transactional(readOnly = true)
    public List<FeatureData> getAllFeatures() {
        return featureDao.findAll().stream()
                .map(FeatureData::new)
                .collect(Collectors.toList());
    }

    /*
	 * This method uses @GetMapping as well but specifies "/{id}" as it obtains the data from the ID number.
	 * @PathVariable will take the ID and assign it to the method.
	 */
    @Transactional(readOnly = true)
    public FeatureData getFeatureById(Long id) {
        Feature feature = featureDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Feature not found with id " + id));
        return new FeatureData(feature);
    }

	/*
	 * @PutMapping is used to update the specified entity. It does this through the specified ID. 
	 */
    @Transactional
    public FeatureData updateFeature(Long id, FeatureData featureData) {
        Feature feature = featureDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Feature not found with id " + id));
        feature.setName(featureData.getName());
        feature.setDescription(featureData.getDescription());
        return new FeatureData(featureDao.save(feature));
    }

    /*
     * @DeleteMapping will delete the specified entity
     */
    @Transactional
    public void deleteFeature(Long id) {
        Feature feature = featureDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Feature not found with id " + id));
        featureDao.delete(feature);
    }
    
	/*
	 * Handles not found exceptions when an ID doesn't exist.
	 */
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> handleNotFound(EntityNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
