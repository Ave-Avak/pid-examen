package be.iccbxl.pid.reservations_springboot.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import be.iccbxl.pid.reservations_springboot.model.Show;
import be.iccbxl.pid.reservations_springboot.repository.ShowRepository;

@Service
public class ShowService {
	@Autowired
	private ShowRepository showRepository;

	public List<Show> getAllShows() {
		List<Show> shows = new ArrayList<>();
		showRepository.findAll().forEach(shows::add);
		return shows;
	}

	public Show getShow(long id) {
		return showRepository.findById(id);
	}

	public List<Show> getShowsByRoomName(String name) {
		return showRepository.findByRoomName(name);
	}
}
