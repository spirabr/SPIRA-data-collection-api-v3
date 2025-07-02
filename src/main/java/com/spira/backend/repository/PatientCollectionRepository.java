package com.spira.backend.repository;

import com.spira.backend.model.patient.PatientCollection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientCollectionRepository extends JpaRepository<PatientCollection, Long> {

}
