package dealer.inventory.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import dealer.inventory.controller.model.BrandData;
import dealer.inventory.dao.BrandDao;
import dealer.inventory.entity.Brand;
import jakarta.persistence.EntityNotFoundException;


/*The @Service makes this class a service component
 * The @Autowired makes spring automatically inject the corresponding instance of the dao
 */
@Service
public class BrandService {

    @Autowired
    private BrandDao brandDao;

    
    /*
     * The @Transactional starts a transaction so that if it fails, it's rolled back and nothing is inserted.
     * The brandData.toBrand converts the data into the entity and the save line saves it.
     * It'll then return the saved content.
     */
    @Transactional
    public BrandData saveBrand(BrandData brandData) {
        Brand brand = brandData.toBrand();
        Brand saved = brandDao.save(brand);
        return new BrandData(saved);
    }

    /*
     * This method isn't supposed to update anything so it is set to read only to keep things cleaner.
     * It start by finding all brands in the database, converting them with .map, and finally returns the list.
     */
    @Transactional(readOnly = true)
    public List<BrandData> getAllBrands() {
        return brandDao.findAll().stream()
                .map(BrandData::new)
                .collect(Collectors.toList());
    }

    /*
     * This method is similar to the one above it, but gets only a single brand by its ID.
     * It will throw and exception if the ID specified is not found, so that it handles the error correctly.
     */
    @Transactional(readOnly = true)
    public BrandData getBrandById(Long id) {
        Brand brand = brandDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Brand not found with id " + id));
        return new BrandData(brand);
    }

    /*
     * The following method is used to update brand names.
     * It will search for the Brand ID like the method above it, then calls on the name
     * field to update it.
     */
    @Transactional
    public BrandData updateBrand(Long id, BrandData brandData) {
        Brand brand = brandDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Brand not found with id " + id));
        brand.setName(brandData.getName());
        Brand updated = brandDao.save(brand);
        return new BrandData(updated);
    }

    /*
     * The following method is used to delete the specified brand found by the ID
     */
    @Transactional
    public void deleteBrand(Long id) {
        Brand brand = brandDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Brand not found with id " + id));
        brandDao.delete(brand);
    }
}
