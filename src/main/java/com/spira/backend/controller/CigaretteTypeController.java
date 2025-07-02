package com.spira.backend.controller;

import com.spira.backend.dto.ApiResponse;
import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.model.cigarette.CigaretteType;
import com.spira.backend.service.CigaretteTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cigarette-types")
public class CigaretteTypeController {
    private static final Logger logger = LoggerFactory.getLogger(CigaretteTypeController.class);

    @Autowired
    private CigaretteTypeService cigaretteTypeService;

    @PostMapping
    @Operation(summary = "Create Cigarette Type", description = "Create a new cigarette type")
    public ResponseEntity<ApiResponse<CigaretteType>> createCigaretteType(
            @Parameter(description = "Cigarette type details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Creating cigarette type: {}", createUpdateParameterDTO.getName());
        CigaretteType cigaretteType = cigaretteTypeService.createCigaretteType(createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Cigarette type created successfully", cigaretteType));
    }

    @GetMapping
    @Operation(summary = "Get All Cigarette Types", description = "Retrieve all cigarette types")
    public ResponseEntity<ApiResponse<List<CigaretteType>>> getAllCigaretteTypes() {
        List<CigaretteType> cigaretteTypes = cigaretteTypeService.getAllCigaretteTypes();
        return ResponseEntity.ok(new ApiResponse<>(true, "Cigarette types retrieved successfully", cigaretteTypes));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Cigarette Type by ID", description = "Retrieve a cigarette type by its ID")
    public ResponseEntity<ApiResponse<CigaretteType>> getCigaretteTypeById(
            @Parameter(description = "Cigarette type ID", required = true) @PathVariable Long id) {
        CigaretteType cigaretteType = cigaretteTypeService.getCigaretteTypeById(id);
        if (cigaretteType != null) {
            return ResponseEntity.ok(new ApiResponse<>(true, "Cigarette type retrieved successfully", cigaretteType));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Cigarette Type", description = "Update an existing cigarette type")
    public ResponseEntity<ApiResponse<CigaretteType>> updateCigaretteType(
            @Parameter(description = "Cigarette type ID", required = true) @PathVariable Long id,
            @Parameter(description = "Updated cigarette type details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Updating cigarette type with ID: {}", id);
        CigaretteType updatedCigaretteType = cigaretteTypeService.updateCigaretteType(id, createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Cigarette type updated successfully", updatedCigaretteType));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Cigarette Type", description = "Delete a cigarette type by ID")
    public ResponseEntity<ApiResponse<String>> deleteCigaretteType(
            @Parameter(description = "Cigarette type ID", required = true) @PathVariable Long id) {
        logger.info("Deleting cigarette type with ID: {}", id);
        cigaretteTypeService.deleteCigaretteType(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Cigarette type deleted successfully", null));
    }
}