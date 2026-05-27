package be.iccbxl.pid.reservations_springboot.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@Entity
@Table(name="rooms")
public class Room {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message="Le nom de la salle ne peut pas être vide.")
	@Size(min=1, max=60, message="Le nom de la salle doit faire entre 1 et 60 caractères.")
	private String name;

	@NotNull(message="Le nombre de places est obligatoire.")
	@Min(value=1, message="Le nombre de places doit être supérieur à zéro.")
	private Short seats;

	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="location_id", nullable=false)
	private Location location;

	// Relation bidirectionnelle vers Representation :
	// une salle peut être utilisée pour plusieurs représentations (cf. brief)
	@OneToMany(mappedBy="room", fetch=FetchType.LAZY)
	@EqualsAndHashCode.Exclude
	@ToString.Exclude
	private List<Representation> representations = new ArrayList<>();

	public Room addRepresentation(Representation representation) {
		if(!this.representations.contains(representation)) {
			this.representations.add(representation);
			representation.setRoom(this);
		}
		return this;
	}

	public Room removeRepresentation(Representation representation) {
		if(this.representations.contains(representation)) {
			this.representations.remove(representation);
			if(representation.getRoom() == this) {
				representation.setRoom(null);
			}
		}
		return this;
	}

	@Override
	public String toString() {
		return name;
	}
}
