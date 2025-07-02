package com.spira.backend.repository;

import com.spira.backend.model.patient.PatientAudio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientAudioRepository extends JpaRepository<PatientAudio, Long> {

}
