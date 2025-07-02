package com.spira.backend.repository;

import com.spira.backend.model.smoker.Smoker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SmokerRepository extends JpaRepository<Smoker, Long> {
}