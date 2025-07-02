package com.spira.backend.repository;

import com.spira.backend.model.respiratory.RespiratoryInsufficiency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RespiratoryInsufficiencyRepository extends JpaRepository<RespiratoryInsufficiency, Long> {
}