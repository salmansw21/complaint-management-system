package com.cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cms.model.Complaint;
import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
	List<Complaint> findByCreatedById(Long userId);
}