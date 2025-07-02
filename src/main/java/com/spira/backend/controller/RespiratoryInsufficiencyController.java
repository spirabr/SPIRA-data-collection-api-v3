package com.spira.backend.controller;

import com.spira.backend.dto.ApiResponse;
import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.model.respiratory.RespiratoryInsufficiency;
import com.spira.backend.service.RespiratoryInsufficiencyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/respiratory-insufficiencies")
public class RespiratoryInsufficiencyController {
    private static final Logger logger = LoggerFactory.getLogger(RespiratoryInsufficiencyController.class);

    @Autowired
    private RespiratoryInsufficiencyService respiratoryInsufficiencyService;

    @PostMapping
    @Operation(summary = "Create Respiratory Insufficiency", description = "Create a new respiratory insufficiency type")
    public ResponseEntity<ApiResponse<RespiratoryInsufficiency>> createRespiratoryInsufficiency(
            @Parameter(description = "Respiratory insufficiency details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Creating respiratory insufficiency: {}", createUpdateParameterDTO.getName());
        RespiratoryInsufficiency respiratoryInsufficiency = respiratoryInsufficiencyService.createRespiratoryInsufficiency(createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Respiratory insufficiency created successfully", respiratoryInsufficiency));
    }

    @GetMapping
    @Operation(summary = "Get All Respiratory Insufficiencies", description = "Retrieve all respiratory insufficiencies")
    public ResponseEntity<ApiResponse<List<RespiratoryInsufficiency>>> getAllRespiratoryInsufficiencies() {
        List<RespiratoryInsufficiency> respiratoryInsufficiencies = respiratoryInsufficiencyService.getAllRespiratoryInsufficiencies();
        return ResponseEntity.ok(new ApiResponse<>(true, "Respiratory insufficiencies retrieved successfully", respiratoryInsufficiencies));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Respiratory Insufficiency by ID", description = "Retrieve a respiratory insufficiency by its ID")
    public ResponseEntity<ApiResponse<RespiratoryInsufficiency>> getRespiratoryInsufficiencyById(
            @Parameter(description = "Respiratory insufficiency ID", required = true) @PathVariable Long id) {
        RespiratoryInsufficiency respiratoryInsufficiency = respiratoryInsufficiencyService.getRespiratoryInsufficiencyById(id);
        if (respiratoryInsufficiency != null) {
            return ResponseEntity.ok(new ApiResponse<>(true, "Respiratory insufficiency retrieved successfully", respiratoryInsufficiency));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Respiratory Insufficiency", description = "Update an existing respiratory insufficiency")
    public ResponseEntity<ApiResponse<RespiratoryInsufficiency>> updateRespiratoryInsufficiency(
            @Parameter(description = "Respiratory insufficiency ID", required = true) @PathVariable Long id,
            @Parameter(description = "Updated respiratory insufficiency details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Updating respiratory insufficiency with ID: {}", id);
        RespiratoryInsufficiency updatedRespiratoryInsufficiency = respiratoryInsufficiencyService.updateRespiratoryInsufficiency(id, createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Respiratory insufficiency updated successfully", updatedRespiratoryInsufficiency));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Respiratory Insufficiency", description = "Delete a respiratory insufficiency by ID")
    public ResponseEntity<ApiResponse<String>> deleteRespiratoryInsufficiency(
            @Parameter(description = "Respiratory insufficiency ID", required = true) @PathVariable Long id) {
        logger.info("Deleting respiratory insufficiency with ID: {}", id);
        respiratoryInsufficiencyService.deleteRespiratoryInsufficiency(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Respiratory insufficiency deleted successfully", null));
    }
}