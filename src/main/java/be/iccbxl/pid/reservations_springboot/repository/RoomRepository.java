package be.iccbxl.pid.reservations_springboot.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import be.iccbxl.pid.reservations_springboot.model.Room;

public interface RoomRepository extends CrudRepository<Room, Long> {
	Room findById(long id);

	List<Room> findByName(String name);
}
