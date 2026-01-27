package com.spira.backend.controller;

import com.spira.backend.dto.ApiResponse;
import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.model.cessation.CessationTime;
import com.spira.backend.service.CessationTimeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cessation-times")
public class CessationTimeController {
    private static final Logger logger = LoggerFactory.getLogger(CessationTimeController.class);

    @Autowired
    private CessationTimeService cessationTimeService;

    @PostMapping
    @Operation(summary = "Create Cessation Time", description = "Create a new cessation time")
    public ResponseEntity<ApiResponse<CessationTime>> createCessationTime(
            @Parameter(description = "Cessation time details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Creating cessation time: {}", createUpdateParameterDTO.getName());
        CessationTime cessationTime = cessationTimeService.createCessationTime(createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Cessation time created successfully", cessationTime));
    }

    @GetMapping
    @Operation(summary = "Get All Cessation Times", description = "Retrieve all cessation times")
    public ResponseEntity<ApiResponse<List<CessationTime>>> getAllCessationTimes() {
        List<CessationTime> cessationTimes = cessationTimeService.getAllCessationTimes();
        return ResponseEntity.ok(new ApiResponse<>(true, "Cessation times retrieved successfully", cessationTimes));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Cessation Time by ID", description = "Retrieve a cessation time by its ID")
    public ResponseEntity<ApiResponse<CessationTime>> getCessationTimeById(
            @Parameter(description = "Cessation time ID", required = true) @PathVariable Long id) {
        CessationTime cessationTime = cessationTimeService.getCessationTimeById(id);
        if (cessationTime != null) {
            return ResponseEntity.ok(new ApiResponse<>(true, "Cessation time retrieved successfully", cessationTime));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/valid")
    @Operation(summary = "Get valid cessation times", description = "Get only non-excluded cessation times")
    public ResponseEntity<ApiResponse<List<CessationTime>>> getValidCessationTimes() {
        List<CessationTime> validTimes = cessationTimeService.getCessationTimeValid();
        return ResponseEntity.ok(new ApiResponse<>(true, "Valid cessation times retrieved successfully", validTimes));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Cessation Time", description = "Update an existing cessation time")
    public ResponseEntity<ApiResponse<CessationTime>> updateCessationTime(
            @Parameter(description = "Cessation time ID", required = true) @PathVariable Long id,
            @Parameter(description = "Updated cessation time details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Updating cessation time with ID: {}", id);
        CessationTime updatedCessationTime = cessationTimeService.updateCessationTime(id, createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Cessation time updated successfully", updatedCessationTime));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Cessation Time", description = "Delete a cessation time by ID")
    public ResponseEntity<ApiResponse<String>> deleteCessationTime(
            @Parameter(description = "Cessation time ID", required = true) @PathVariable Long id) {
        logger.info("Deleting cessation time with ID: {}", id);
        cessationTimeService.deleteCessationTime(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Cessation time deleted successfully", null));
    }
}