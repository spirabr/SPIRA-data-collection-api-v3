package com.spira.backend.repository;

import com.spira.backend.model.comorbidity.Comorbidity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComorbidityRepository extends JpaRepository<Comorbidity, Long> {
}