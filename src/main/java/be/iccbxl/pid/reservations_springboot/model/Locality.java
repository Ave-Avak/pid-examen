package be.iccbxl.pid.reservations_springboot.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name="localities")
public class Locality {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;

	@Column(name="postal_code", nullable=false, length=6)
	private String postalCode;

	@Column(nullable=false, length=60)
	private String locality;

	@Override
	public String toString() {
		return postalCode + " " + locality;
	}
}
