package com.spira.backend.controller;

import com.spira.backend.dto.ApiResponse;
import com.spira.backend.dto.collect.PatientDTO;
import com.spira.backend.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/patients")
public class PatientController {
    private static final Logger logger = LoggerFactory.getLogger(PatientController.class);

    @Autowired
    private PatientService patientService;

    @PostMapping
    @Operation(summary = "Create Patient", description = "Create a new patient with all relevant data")
    public ResponseEntity<ApiResponse<PatientDTO>> createPatient(
            @Parameter(description = "Patient details", required = true) @RequestBody PatientDTO patientDTO) {
        try {
            logger.info("Creating patient with identifier: {}", patientDTO.identifier());
            PatientDTO savedPatient = patientService.createPatient(patientDTO);
            return ResponseEntity.ok(new ApiResponse<>(true, "Patient created successfully", savedPatient));
        } catch (Exception e) {
            logger.error("Failed to create patient: {}", e.getMessage(), e);
            return ResponseEntity.status(500).body(new ApiResponse<>(false, "Failed to create patient", null));
        }
    }

    @PostMapping("/{patientId}/audio")
    @Operation(summary = "Upload Audio", description = "Upload audio file for a patient")
    public ResponseEntity<ApiResponse<String>> uploadAudio(
            @Parameter(description = "Patient ID", required = true) @PathVariable Long patientId,
            @Parameter(description = "Audio type", required = true) @RequestParam("type") String audioType,
            @Parameter(description = "Audio file", required = true) @RequestParam("file") MultipartFile file) {
        try {
            logger.info("Uploading {} audio for patient ID: {}", audioType, patientId);
            patientService.uploadAudio(patientId, file, audioType);
            return ResponseEntity.ok(new ApiResponse<>(true, String.format("%s audio uploaded successfully", audioType), null));
        } catch (IOException e) {
            logger.error("Failed to upload {} audio for patient ID {}: {}", audioType, patientId, e.getMessage(), e);
            return ResponseEntity.status(500).body(new ApiResponse<>(false, "Failed to upload audio", null));
        } catch (Exception e) {
            logger.error("Unexpected error occurred while uploading {} audio for patient ID {}: {}", audioType, patientId, e.getMessage(), e);
            return ResponseEntity.status(500).body(new ApiResponse<>(false, "Unexpected error occurred", null));
        }
    }
}
