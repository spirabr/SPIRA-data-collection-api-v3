package com.spira.backend.repository;

import com.spira.backend.model.cigarette.CigaretteType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CigaretteTypeRepository extends JpaRepository<CigaretteType, Long> {
}