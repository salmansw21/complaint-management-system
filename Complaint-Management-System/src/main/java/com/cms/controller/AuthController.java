package com.cms.controller;

import com.cms.model.User;
import com.cms.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class AuthController {
	private final UserService userService;

	public AuthController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping("/login")
	public String login() {
		return "auth/login";
	}

	@GetMapping("/register")
	public String registerForm(Model model) {
		model.addAttribute("user", new User());
		return "auth/register";
	}

	@PostMapping("/register")
	public String register(@Valid User user, BindingResult br, Model model) {
		if (br.hasErrors())
			return "auth/register";
		if (userService.existsByUsername(user.getUsername())) {
			model.addAttribute("error", "Username already taken");
			return "auth/register";
		}
		if (userService.existsByEmail(user.getEmail())) {
			model.addAttribute("error", "Email already used");
			return "auth/register";
		}
		userService.registerNewUser(user);
		return "redirect:/auth/login?registered";
	}
}
