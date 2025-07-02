package com.spira.backend.controller;

import com.spira.backend.dto.ApiResponse;
import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.model.health.HealthPerception;
import com.spira.backend.service.HealthPerceptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/health-perceptions")
public class HealthPerceptionController {
    private static final Logger logger = LoggerFactory.getLogger(HealthPerceptionController.class);

    @Autowired
    private HealthPerceptionService healthPerceptionService;

    @PostMapping
    @Operation(summary = "Create Health Perception", description = "Create a new health perception")
    public ResponseEntity<ApiResponse<HealthPerception>> createHealthPerception(
            @Parameter(description = "Health perception details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Creating health perception: {}", createUpdateParameterDTO.getName());
        HealthPerception healthPerception = healthPerceptionService.createHealthPerception(createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Health perception created successfully", healthPerception));
    }

    @GetMapping
    @Operation(summary = "Get All Health Perceptions", description = "Retrieve all health perceptions")
    public ResponseEntity<ApiResponse<List<HealthPerception>>> getAllHealthPerceptions() {
        List<HealthPerception> healthPerceptions = healthPerceptionService.getAllHealthPerceptions();
        return ResponseEntity.ok(new ApiResponse<>(true, "Health perceptions retrieved successfully", healthPerceptions));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Health Perception by ID", description = "Retrieve a health perception by its ID")
    public ResponseEntity<ApiResponse<HealthPerception>> getHealthPerceptionById(
            @Parameter(description = "Health perception ID", required = true) @PathVariable Long id) {
        HealthPerception healthPerception = healthPerceptionService.getHealthPerceptionById(id);
        if (healthPerception != null) {
            return ResponseEntity.ok(new ApiResponse<>(true, "Health perception retrieved successfully", healthPerception));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Health Perception", description = "Update an existing health perception")
    public ResponseEntity<ApiResponse<HealthPerception>> updateHealthPerception(
            @Parameter(description = "Health perception ID", required = true) @PathVariable Long id,
            @Parameter(description = "Updated health perception details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Updating health perception with ID: {}", id);
        HealthPerception updatedHealthPerception = healthPerceptionService.updateHealthPerception(id, createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Health perception updated successfully", updatedHealthPerception));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Health Perception", description = "Delete a health perception by ID")
    public ResponseEntity<ApiResponse<String>> deleteHealthPerception(
            @Parameter(description = "Health perception ID", required = true) @PathVariable Long id) {
        logger.info("Deleting health perception with ID: {}", id);
        healthPerceptionService.deleteHealthPerception(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Health perception deleted successfully", null));
    }
}