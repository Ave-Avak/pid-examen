package be.iccbxl.pid.reservations_springboot.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name="representations")
public class Representation {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;

	@NotNull(message="Le spectacle est obligatoire.")
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="show_id", nullable=false)
	private Show show;

	@NotNull(message="La date et l'heure sont obligatoires.")
	@Column(nullable=false)
	private LocalDateTime schedule;

	@NotNull(message="La salle est obligatoire.")
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="room_id", nullable=false)
	private Room room;

	@Override
	public String toString() {
		return schedule + " - " + (show != null ? show.getTitle() : "?");
	}
}
