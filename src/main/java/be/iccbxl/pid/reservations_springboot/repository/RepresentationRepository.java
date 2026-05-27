package be.iccbxl.pid.reservations_springboot.repository;

import java.time.LocalDateTime;

import org.springframework.data.repository.CrudRepository;

import be.iccbxl.pid.reservations_springboot.model.Representation;

public interface RepresentationRepository extends CrudRepository<Representation, Long> {
	Representation findById(long id);

	boolean existsByRoomIdAndSchedule(Long roomId, LocalDateTime schedule);
}
