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
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@Entity
@Table(name="locations")
public class Location {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;

	private String slug;

	private String designation;

	private String address;

	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="locality_id", nullable=false)
	private Locality locality;

	private String website;

	private String phone;

	@OneToMany(mappedBy="location", fetch=FetchType.LAZY)
	@EqualsAndHashCode.Exclude
	@ToString.Exclude
	private List<Room> rooms = new ArrayList<>();

	public Location addRoom(Room room) {
		if(!this.rooms.contains(room)) {
			this.rooms.add(room);
			room.setLocation(this);
		}
		return this;
	}

	public Location removeRoom(Room room) {
		if(this.rooms.contains(room)) {
			this.rooms.remove(room);
			if(room.getLocation() == this) {
				room.setLocation(null);
			}
		}
		return this;
	}

	@Override
	public String toString() {
		return designation;
	}
}
