package be.iccbxl.pid.reservations_springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import be.iccbxl.pid.reservations_springboot.model.Show;

public interface ShowRepository extends CrudRepository<Show, Long> {
	Show findById(long id);
	@Query("SELECT DISTINCT s FROM Show s "
		+ "JOIN s.representations r "
		+ "JOIN r.room rm "
		+ "WHERE rm.name = :name")
	List<Show> findByRoomName(@Param("name") String name);
}
