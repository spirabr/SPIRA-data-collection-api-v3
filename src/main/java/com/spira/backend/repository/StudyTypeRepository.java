package com.spira.backend.repository;

import com.spira.backend.model.study.StudyType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudyTypeRepository extends JpaRepository<StudyType, Long> {
}

