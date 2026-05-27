package be.iccbxl.pid.reservations_springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import be.iccbxl.pid.reservations_springboot.model.Show;
import be.iccbxl.pid.reservations_springboot.service.ShowService;

@Controller
public class ShowController {
	@Autowired
	ShowService service;

	@GetMapping("/shows")
	public String index(Model model) {
		List<Show> shows = service.getAllShows();
		model.addAttribute("shows", shows);
		model.addAttribute("title", "Liste des spectacles");
		return "show/index";
	}

	
	@GetMapping("/shows/{id}")
	public String show(Model model, @PathVariable("id") long id) {
		Show show = service.getShow(id);
		model.addAttribute("show", show);
		model.addAttribute("title", "Fiche d'un spectacle");
		return "show/show";
	}

	@GetMapping("/rooms/{name}/shows")
	public String showsByRoom(Model model, @PathVariable("name") String name) {
		List<Show> shows = service.getShowsByRoomName(name);
		model.addAttribute("shows", shows);
		model.addAttribute("roomName", name);
		model.addAttribute("title", "Spectacles de la salle " + name);
		return "show/by-room";
	}
}
