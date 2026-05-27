package be.iccbxl.pid.reservations_springboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import be.iccbxl.pid.reservations_springboot.dto.RepresentationDto;
import be.iccbxl.pid.reservations_springboot.model.Representation;
import be.iccbxl.pid.reservations_springboot.model.Room;
import be.iccbxl.pid.reservations_springboot.model.Show;
import be.iccbxl.pid.reservations_springboot.repository.RepresentationRepository;
import be.iccbxl.pid.reservations_springboot.repository.RoomRepository;
import be.iccbxl.pid.reservations_springboot.repository.ShowRepository;

@Service
public class RepresentationService {
	@Autowired
	private RepresentationRepository representationRepository;

	@Autowired
	private ShowRepository showRepository;

	@Autowired
	private RoomRepository roomRepository;

	public Representation createFromDto(RepresentationDto dto) {
		Show show = showRepository.findById(dto.getShowId().longValue());
		Room room = roomRepository.findById(dto.getRoomId().longValue());

		if(show == null || room == null) {
			return null;
		}

		Representation representation = new Representation();
		representation.setShow(show);
		representation.setRoom(room);
		representation.setSchedule(dto.getSchedule());

		representationRepository.save(representation);

		return representation;
	}
}
