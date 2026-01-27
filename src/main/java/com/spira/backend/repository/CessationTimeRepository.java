package com.spira.backend.repository;

import com.spira.backend.model.cessation.CessationTime;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CessationTimeRepository extends JpaRepository<CessationTime, Long> {
    List<CessationTime> findByExcluidoFalse();
}