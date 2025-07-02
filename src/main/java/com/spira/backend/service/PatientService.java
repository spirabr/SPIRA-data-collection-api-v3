package com.spira.backend.service;

import com.spira.backend.dto.collect.PatientDTO;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface PatientService {

    void uploadAudio(Long patientId, MultipartFile file, String audioType) throws IOException;

    PatientDTO createPatient(PatientDTO patientDTO);
}

