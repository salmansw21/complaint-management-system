package com.cms.service;

import com.cms.model.User;
import com.cms.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
@Transactional
public class UserService {
	private final UserRepository repo;
	private final PasswordEncoder passwordEncoder;

	public UserService(UserRepository repo, PasswordEncoder passwordEncoder) {
		this.repo = repo;
		this.passwordEncoder = passwordEncoder;
	}

	public Optional<User> findByUsername(String username) {
		return repo.findByUsername(username);
	}

	public Optional<User> findById(Long id) {
		return repo.findById(id);
	}

	public User save(User user) {
		return repo.save(user);
	}

	public boolean existsByUsername(String username) {
		return repo.existsByUsername(username);
	}

	public boolean existsByEmail(String email) {
		return repo.existsByEmail(email);
	}

	public User registerNewUser(User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		user.setRole("ROLE_USER");
		user.setEnabled(true);
		return repo.save(user);
	}
}