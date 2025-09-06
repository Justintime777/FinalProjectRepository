package dealer.inventory.entity;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


/*
 * @Entity is used to mark this as an entity class, mapping it to a database table.
 * @Getter and @Setter will generate getters and setters for all fields. (@Data could have
 * also been used but it can unintentionally cause infinite loops.)
 * @NoArgsConstructor automatically generates a constructor with no parameters which is necessary for entities in JPA
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Location {

	/*
	 * @ID specifies which field is the primary key of the entity
	 * @GeneratedValue will auto increment an ID for the entity
	 * The class then specifies the fields in the entity and what types they are.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long locationId;
	
	private String dealerName;
	private String address;
	private String city;
	private String state_name;
	
	public Location(String dealerName, String address, String city, String state_name) {
		this.dealerName = dealerName;
	    this.address = address;
	    this.city = city;
	    this.state_name = state_name;
	}
	
	/*
	 * The @ToString.Exclude prevents circular referencing.
	 * This is a One to Many Entity relationship as One Location can have Many Vehicles.
	 * @JsonBackReference will prevent infinite recursions.
	 * CascadeType.All ensures that any CRUD operations to the location will affect the vehicles in those
	 * locations as well. OrphanRemoval ensures that the vehicle will be removed from the database if the location is deleted.
	 */
	@ToString.Exclude
	@OneToMany(mappedBy = "location", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference
	private Set<Vehicle> vehicles = new HashSet<>();
}
