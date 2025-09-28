package com.cms.controller;

import com.cms.model.Complaint;
import com.cms.model.User;
import com.cms.service.ComplaintService;
import com.cms.service.ComplaintTypeService;
import com.cms.service.UserService;
import jakarta.validation.Valid;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.BindingResult;
import java.security.Principal;

@Controller
@RequestMapping("/complaints")
public class ComplaintController {
	private final ComplaintService complaintService;
	private final UserService userService;
	private final ComplaintTypeService typeService;

	public ComplaintController(ComplaintService complaintService, UserService userService,
			ComplaintTypeService typeService) {
		this.complaintService = complaintService;
		this.userService = userService;
		this.typeService = typeService;
	}

	@GetMapping
	public String list(Model model, Principal principal) {
		User u = userService.findByUsername(principal.getName()).orElseThrow();
		if (u.getRole().contains("ADMIN"))
			model.addAttribute("complaints", complaintService.findAll());
		else
			model.addAttribute("complaints", complaintService.findByUser(u.getId()));
		return "complaints/list";
	}
	
	 @GetMapping("/my")
	    public String myComplaints(Model model, Principal principal) {
	        User u = userService.findByUsername(principal.getName()).orElseThrow();
	        model.addAttribute("complaints", complaintService.findByUser(u.getId()));
	        return "complaints/list";
	    }

	@GetMapping("/new")
	public String newForm(Model model) {
		model.addAttribute("complaint", new Complaint());
		model.addAttribute("types", typeService.findAll());
		return "complaints/new";
	}

	@PostMapping
	public String create(@Valid Complaint complaint, BindingResult br, Principal principal, Model model) {
		if (br.hasErrors()) {
			model.addAttribute("types", typeService.findAll());
			return "complaints/new";
		}
		User u = userService.findByUsername(principal.getName()).orElseThrow();
		complaint.setCreatedBy(u);
		complaintService.create(complaint);
		return "redirect:/complaints";
	}

	@GetMapping("/{id}")
	public String view(@PathVariable Long id, Model model) {
		Complaint c = complaintService.findById(id).orElseThrow();
		model.addAttribute("complaint", c);
		return "complaints/view";
	}

	@PostMapping("/{id}/status")
	public String changeStatus(@PathVariable Long id, @RequestParam String status) {
		Complaint c = complaintService.findById(id).orElseThrow();
		c.setStatus(status);
		complaintService.update(c);
		return "redirect:/complaints/" + id;
	}

	@GetMapping("/delete/{id}")
	public String delete(@PathVariable Long id) {
		complaintService.delete(id);
		return "redirect:/complaints";
	}
	
	@PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{id}/reply")
    public String replyToComplaint(@PathVariable Long id,
                                   @RequestParam("reply") String replyText,
                                   Model model) {
        // save reply in DB (via ComplaintService)
        complaintService.addReply(id, replyText);

        return "redirect:/complaints/" + id; // reload complaint details page
    }
}