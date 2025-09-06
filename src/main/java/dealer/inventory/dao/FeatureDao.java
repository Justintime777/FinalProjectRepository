package dealer.inventory.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import dealer.inventory.entity.Feature;

	//The following code tells JPA to make a repository that manages the specified entity of type Long.
	public interface FeatureDao extends JpaRepository<Feature, Long> {

	
}
