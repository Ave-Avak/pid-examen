package be.iccbxl.pid.reservations_springboot.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@Entity
@Table(name="shows")
public class Show {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;

	private String slug;

	private String title;

	private String posterUrl;

	private Boolean bookable = true;

	private BigDecimal price = BigDecimal.ZERO;

	@OneToMany(mappedBy="show", fetch=FetchType.LAZY)
	@EqualsAndHashCode.Exclude
	@ToString.Exclude
	private List<Representation> representations = new ArrayList<>();

	public Show addRepresentation(Representation representation) {
		if(!this.representations.contains(representation)) {
			this.representations.add(representation);
			representation.setShow(this);
		}
		return this;
	}

	public Show removeRepresentation(Representation representation) {
		if(this.representations.contains(representation)) {
			this.representations.remove(representation);
			if(representation.getShow() == this) {
				representation.setShow(null);
			}
		}
		return this;
	}

	@Override
	public String toString() {
		return title;
	}
}
