package dealer.inventory.entity;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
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
public class Feature {

	
	/*
	 * @ID specifies which field is the primary key of the entity
	 * @GeneratedValue will auto increment an ID for the entity
	 * The class then specifies the fields in the entity and what types they are.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long featureId;
	
	private String name;
	private String description;
	
	
	/*
	 * The @ToString.Exclude prevents circular referencing.
	 * This is a Many to Many Entity Relationship as each Vehicle can have multiple Features and multiple Features can belong to many Vehicles.
	 * @JsonIgnore will prevent recursions when serializing the features object.
	 */
	@ToString.Exclude
	@ManyToMany(mappedBy = "features")
	@JsonIgnore
	private Set<Vehicle> vehicles = new HashSet<>();
	
	
}
