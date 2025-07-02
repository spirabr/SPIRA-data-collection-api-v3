package com.spira.backend.controller;

import com.spira.backend.dto.ApiResponse;
import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.model.comorbidity.Comorbidity;
import com.spira.backend.service.ComorbidityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comorbidities")
public class ComorbidityController {
    private static final Logger logger = LoggerFactory.getLogger(ComorbidityController.class);

    @Autowired
    private ComorbidityService comorbidityService;

    @PostMapping
    @Operation(summary = "Create Comorbidity", description = "Create a new comorbidity")
    public ResponseEntity<ApiResponse<Comorbidity>> createComorbidity(
            @Parameter(description = "Comorbidity details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Creating comorbidity: {}", createUpdateParameterDTO.getName());
        Comorbidity comorbidity = comorbidityService.createComorbidity(createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Comorbidity created successfully", comorbidity));
    }

    @GetMapping
    @Operation(summary = "Get All Comorbidities", description = "Retrieve all comorbidities")
    public ResponseEntity<ApiResponse<List<Comorbidity>>> getAllComorbidities() {
        List<Comorbidity> comorbidities = comorbidityService.getAllComorbidities();
        return ResponseEntity.ok(new ApiResponse<>(true, "Comorbidities retrieved successfully", comorbidities));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Comorbidity by ID", description = "Retrieve a comorbidity by its ID")
    public ResponseEntity<ApiResponse<Comorbidity>> getComorbidityById(
            @Parameter(description = "Comorbidity ID", required = true) @PathVariable Long id) {
        Comorbidity comorbidity = comorbidityService.getComorbidityById(id);
        if (comorbidity != null) {
            return ResponseEntity.ok(new ApiResponse<>(true, "Comorbidity retrieved successfully", comorbidity));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Comorbidity", description = "Update an existing comorbidity")
    public ResponseEntity<ApiResponse<Comorbidity>> updateComorbidity(
            @Parameter(description = "Comorbidity ID", required = true) @PathVariable Long id,
            @Parameter(description = "Updated comorbidity details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Updating comorbidity with ID: {}", id);
        Comorbidity updatedComorbidity = comorbidityService.updateComorbidity(id, createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Comorbidity updated successfully", updatedComorbidity));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Comorbidity", description = "Delete a comorbidity by ID")
    public ResponseEntity<ApiResponse<String>> deleteComorbidity(
            @Parameter(description = "Comorbidity ID", required = true) @PathVariable Long id) {
        logger.info("Deleting comorbidity with ID: {}", id);
        comorbidityService.deleteComorbidity(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Comorbidity deleted successfully", null));
    }
}
