package com.spira.backend.repository;

import com.spira.backend.model.hospitalization.HospitalizationSite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HospitalizationSiteRepository extends JpaRepository<HospitalizationSite, Long> {
}