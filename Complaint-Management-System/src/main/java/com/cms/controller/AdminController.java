package com.cms.controller;

import com.cms.model.ComplaintType;
import com.cms.service.ComplaintTypeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
	private final ComplaintTypeService typeService;

	public AdminController(ComplaintTypeService typeService) {
		this.typeService = typeService;
	}

	@GetMapping("/types")
	public String types(Model model) {
		model.addAttribute("types", typeService.findAll());
		return "admin/types";
	}

	@GetMapping("/types/new")
	public String newTypeForm(Model model) {
		model.addAttribute("type", new ComplaintType());
		return "admin/type-form";
	}

	@PostMapping("/types")
	public String createType(ComplaintType type) {
		typeService.create(type);
		return "redirect:/admin/types";
	}

	@GetMapping("/types/delete/{id}")
	public String deleteType(@PathVariable Long id) {
		typeService.delete(id);
		return "redirect:/admin/types";
	}
}