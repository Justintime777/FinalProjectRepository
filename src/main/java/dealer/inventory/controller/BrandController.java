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

import dealer.inventory.controller.model.BrandData;
import dealer.inventory.service.BrandService;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;

/*
 * @RestController marks this class as a REST controller, it can handle
 * HTTP requests and returns JSON as responses.
 * @RequestMapping sets the base URL path for all end points in this controller. 
 * Each method adds to this base path.
 * @Slf4j enables logging inside this class using the log object
 * (log.info()) without having to manually create a logger.
 * The @Autowired makes spring automatically inject the corresponding instance of the BrandService.
 */
@RestController
@RequestMapping("/dealer_inventory/brand")
@Slf4j
public class BrandController {

	@Autowired
	private BrandService brandService;
	
	/*
	 * @PostMapping tells Spring to handle this method with HTTP POST requests.
	 * This is used to create the vehicle and is logged with log.info.
	 * @ResponseStatus with the Created status will prompt that the brand was created.
	 * @RequestBody takes the creation request and puts it in BrandData which is later returned.
	 */
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public BrandData createdBrand(@RequestBody BrandData brandData) {
		log.info("Creating brand: {}", brandData);
		return brandService.saveBrand(brandData);
	}
	
	
	/*
	 * @GetMapping will get a list of all the brands.
	 */
	@GetMapping
	public List<BrandData> getAllBrands(){
		log.info("Getting all brands");
		return brandService.getAllBrands();
	}
	
	/*
	 * This method uses @GetMapping as well but specifies "/{id}" as it obtains the data from the ID number.
	 * @PathVariable will take the ID and assign it to the method.
	 */
	@GetMapping("/{id}")
	public BrandData getBrandById(@PathVariable Long id) {
		log.info("Getting brand id: {}", id);
		return brandService.getBrandById(id);
	}
	
	/*
	 * @PutMapping is used to update the specified entity. It does this through the specified ID. 
	 */
	@PutMapping("/{id}")
	public BrandData updateBrand(@PathVariable Long id, @RequestBody BrandData brandData) {
		log.info("Updating brand id: {}", id);
		return brandService.updateBrand(id, brandData);
	}
	
	/*
     * @DeleteMapping will delete the specified entity
     */
	@DeleteMapping("/{id}")
	public Map<String, String> deleteBrand(@PathVariable Long id) {
	    log.info("Deleting brand id: {}", id);
	    brandService.deleteBrand(id);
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
