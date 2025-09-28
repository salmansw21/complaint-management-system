package com.cms.service;

import com.cms.model.ComplaintType;
import com.cms.repository.ComplaintTypeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ComplaintTypeService {
	private final ComplaintTypeRepository repo;

	public ComplaintTypeService(ComplaintTypeRepository repo) {
		this.repo = repo;
	}

	public ComplaintType create(ComplaintType t) {
		return repo.save(t);
	}

	public List<ComplaintType> findAll() {
		return repo.findAll();
	}

	public Optional<ComplaintType> findById(Long id) {
		return repo.findById(id);
	}

	public void delete(Long id) {
		repo.deleteById(id);
	}
}