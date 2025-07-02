package com.spira.backend.repository;

import com.spira.backend.model.smoking.SmokingData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SmokingDataRepository extends JpaRepository<SmokingData, Long> {
}