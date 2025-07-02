package com.spira.backend.controller;

import com.spira.backend.dto.ApiResponse;
import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.model.study.StudyType;
import com.spira.backend.service.StudyTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/study-types")
public class StudyTypeController {
    private static final Logger logger = LoggerFactory.getLogger(StudyTypeController.class);

    @Autowired
    private StudyTypeService studyTypeService;

    @PostMapping
    @Operation(summary = "Create Study Type", description = "Create a new study type")
    public ResponseEntity<ApiResponse<StudyType>> createStudyType(
            @Parameter(description = "Study type details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Creating study type: {}", createUpdateParameterDTO.getName());
        StudyType studyType = studyTypeService.createStudyType(createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Study type created successfully", studyType));
    }

    @GetMapping
    @Operation(summary = "Get All Study Types", description = "Retrieve all study types")
    public ResponseEntity<ApiResponse<List<StudyType>>> getAllStudyTypes() {
        List<StudyType> studyTypes = studyTypeService.getAllStudyTypes();
        return ResponseEntity.ok(new ApiResponse<>(true, "Study types retrieved successfully", studyTypes));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Study Type by ID", description = "Retrieve a specific study type by its ID")
    public ResponseEntity<ApiResponse<StudyType>> getStudyTypeById(
            @Parameter(description = "Study type ID", required = true) @PathVariable Long id) {
        logger.info("Fetching study type with ID: {}", id);
        StudyType studyType = studyTypeService.getStudyTypeById(id);
        if (studyType != null) {
            return ResponseEntity.ok(new ApiResponse<>(true, "Study type retrieved successfully", studyType));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse<>(false, "Study type not found", null));
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Study Type", description = "Update an existing study type")
    public ResponseEntity<ApiResponse<StudyType>> updateStudyType(
            @Parameter(description = "Study type ID", required = true) @PathVariable Long id,
            @Parameter(description = "Updated study type details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Updating study type with ID: {}", id);
        StudyType updatedStudyType = studyTypeService.updateStudyType(id, createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Study type updated successfully", updatedStudyType));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Study Type", description = "Delete a study type by ID")
    public ResponseEntity<ApiResponse<String>> deleteStudyType(
            @Parameter(description = "Study type ID", required = true) @PathVariable Long id) {
        logger.info("Deleting study type with ID: {}", id);
        studyTypeService.deleteStudyType(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Study type deleted successfully", null));
    }
}
