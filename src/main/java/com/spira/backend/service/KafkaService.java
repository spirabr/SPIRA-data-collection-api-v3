package com.spira.backend.service;

import com.spira.backend.dto.collect.PatientRequestDTO;

public interface KafkaService {

    void sendPatientData(PatientRequestDTO patientRequestDTO);
}
