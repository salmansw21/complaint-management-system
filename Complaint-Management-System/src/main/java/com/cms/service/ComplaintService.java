package com.cms.service;

import com.cms.model.Complaint;
import com.cms.repository.ComplaintRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ComplaintService {
	private final ComplaintRepository repo;
	
	@Autowired
	private ComplaintRepository complaintRepository;

	public ComplaintService(ComplaintRepository repo) {
		this.repo = repo;
	}

	public Complaint create(Complaint c) {
		c.setStatus("OPEN");
		return repo.save(c);
	}

	public Optional<Complaint> findById(Long id) {
		return repo.findById(id);
	}

	public List<Complaint> findAll() {
		return repo.findAll();
	}

	public List<Complaint> findByUser(Long userId) {
		return repo.findByCreatedById(userId);
	}

	public Complaint update(Complaint c) {
		return repo.save(c);
	}

	public void delete(Long id) {
		repo.deleteById(id);
	}

	

	public void addReply(Long complaintId, String replyText) {
		Complaint complaint = complaintRepository.findById(complaintId)
				.orElseThrow(() -> new RuntimeException("Complaint not found"));
		complaint.setReply(replyText); // assuming you have a reply field in Complaint entity
		complaintRepository.save(complaint);
	}
}