package be.iccbxl.pid.reservations_springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import be.iccbxl.pid.reservations_springboot.dto.RepresentationDto;
import be.iccbxl.pid.reservations_springboot.model.Representation;
import be.iccbxl.pid.reservations_springboot.service.RepresentationService;
import be.iccbxl.pid.reservations_springboot.service.RoomService;
import be.iccbxl.pid.reservations_springboot.service.ShowService;
import jakarta.validation.Valid;

@Controller
public class RepresentationController {
	@Autowired
	RepresentationService service;

	@Autowired
	ShowService showService;

	@Autowired
	RoomService roomService;

	
	@GetMapping("/representations/create")
	public String create(Model model) {
		if(!model.containsAttribute("representationDto")) {
			model.addAttribute("representationDto", new RepresentationDto());
		}
		model.addAttribute("shows", showService.getAllShows());
		model.addAttribute("rooms", roomService.getAllRooms());
		model.addAttribute("title", "Ajout d'une représentation");
		return "representation/create";
	}

	
	@PostMapping("/representations/create")
	public String store(@Valid @ModelAttribute("representationDto") RepresentationDto representationDto,
			BindingResult bindingResult, Model model, RedirectAttributes redirAttrs) {
		if(bindingResult.hasErrors()) {
			model.addAttribute("shows", showService.getAllShows());
			model.addAttribute("rooms", roomService.getAllRooms());
			model.addAttribute("errorMessage", "Échec de la création de la représentation !");
			return "representation/create";
		}

		Representation representation = service.createFromDto(representationDto);

		if(representation == null) {
			model.addAttribute("shows", showService.getAllShows());
			model.addAttribute("rooms", roomService.getAllRooms());
			model.addAttribute("errorMessage", "Spectacle ou salle introuvable.");
			return "representation/create";
		}

		redirAttrs.addFlashAttribute("successMessage", "Représentation créée avec succès.");
		return "redirect:/shows/" + representation.getShow().getId();
	}
}
