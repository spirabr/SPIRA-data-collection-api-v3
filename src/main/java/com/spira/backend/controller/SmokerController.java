package com.spira.backend.controller;

import com.spira.backend.dto.ApiResponse;
import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.model.smoker.Smoker;
import com.spira.backend.service.SmokerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/smokers")
public class SmokerController {
    private static final Logger logger = LoggerFactory.getLogger(SmokerController.class);

    @Autowired
    private SmokerService smokerService;

    @PostMapping
    @Operation(summary = "Create Smoker Status", description = "Create a new smoker status")
    public ResponseEntity<ApiResponse<Smoker>> createSmoker(
            @Parameter(description = "Smoker status details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Creating smoker status: {}", createUpdateParameterDTO.getName());
        Smoker smoker = smokerService.createSmoker(createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Smoker status created successfully", smoker));
    }

    @GetMapping
    @Operation(summary = "Get All Smokers", description = "Retrieve all smoker statuses")
    public ResponseEntity<ApiResponse<List<Smoker>>> getAllSmokers() {
        List<Smoker> smokers = smokerService.getAllSmokers();
        return ResponseEntity.ok(new ApiResponse<>(true, "Smoker statuses retrieved successfully", smokers));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Smoker by ID", description = "Retrieve a smoker status by its ID")
    public ResponseEntity<ApiResponse<Smoker>> getSmokerById(
            @Parameter(description = "Smoker ID", required = true) @PathVariable Long id) {
        Smoker smoker = smokerService.getSmokerById(id);
        if (smoker != null) {
            return ResponseEntity.ok(new ApiResponse<>(true, "Smoker status retrieved successfully", smoker));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Smoker Status", description = "Update an existing smoker status")
    public ResponseEntity<ApiResponse<Smoker>> updateSmoker(
            @Parameter(description = "Smoker ID", required = true) @PathVariable Long id,
            @Parameter(description = "Updated smoker status details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Updating smoker status with ID: {}", id);
        Smoker updatedSmoker = smokerService.updateSmoker(id, createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Smoker status updated successfully", updatedSmoker));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Smoker Status", description = "Delete a smoker status by ID")
    public ResponseEntity<ApiResponse<String>> deleteSmoker(
            @Parameter(description = "Smoker ID", required = true) @PathVariable Long id) {
        logger.info("Deleting smoker status with ID: {}", id);
        smokerService.deleteSmoker(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Smoker status deleted successfully", null));
    }
}
