package com.cms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cms.model.ComplaintType;
import java.util.Optional;

public interface ComplaintTypeRepository extends JpaRepository<ComplaintType, Long> {
	Optional<ComplaintType> findByName(String name);
}