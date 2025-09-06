package dealer.inventory.entity;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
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
public class Vehicle {

	/*
	 * @ID specifies which field is the primary key of the entity
	 * @GeneratedValue will auto increment an ID for the entity
	 * The class then specifies the fields in the entity and what types they are.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long vehicleId;
	
	private String model;
	private int vehicle_year;
	private BigDecimal price;
	
	/*
	 * @Enumerated will ensure that the values of condition (Used, New, and Certified) is mapped to a column in the database.
	 * @Column specifies the name as something more specific so java doesn't think it's calling a condition statement.
	 */
	@Enumerated(EnumType.STRING)
	@Column(name = "vehicle_condition")
	private Condition condition;
	
	
	/*
	 * The @ToString.Exclude prevents circular referencing.
	 * This is a Many to One Entity relationship as Many Vehicles can be in one Location.
	 * @JoinColumn specifies the foreign key of the relationship.
	 * @JsonBackReference will prevent infinite recursions.
	 */
	@ToString.Exclude
	@ManyToOne
	@JoinColumn(name = "location_id", nullable = false)
	@JsonBackReference
	private Location location;
	
	/*
	 * The @ToString.Exclude prevents circular referencing.
	 * This is a Many to One Entity relationship as Many Vehicles can be of one brand.
	 * @JoinColumn specifies the foreign key of the relationship.
	 * @JsonBackReference will prevent infinite recursions.
	 */
	@ToString.Exclude
	@ManyToOne
	@JoinColumn(name = "brand_id", nullable = false)
	@JsonBackReference
	private Brand brand;
	
	/*
	 * The @ToString.Exclude prevents circular referencing.
	 * This is a Many to Many Entity Relationship as each Vehicle can have multiple Features and multiple Features can belong to many Vehicles.
	 * @JoinTable specifies the join table connecting the two in the relationship.
	 * The HashSet is used to prevent NullPointerExceptions.
	 */
	@ToString.Exclude
	@ManyToMany
	@JoinTable(
	    name = "vehicle_features",
	    joinColumns = @JoinColumn(name = "vehicle_id"),
	    inverseJoinColumns = @JoinColumn(name = "feature_id")
	)
	private Set<Feature> features = new HashSet<>();
	
	/*
	 * As mentioned above, this enum is used to specify the different Conditions the vehicle can have.
	 */
	  public enum Condition {
	        NEW,
	        USED,
	        CERTIFIED
	    }
}
