package com.spira.backend.controller;

import com.spira.backend.dto.ApiResponse;
import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.model.gender.Gender;
import com.spira.backend.service.GenderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/genders")
public class GenderController {
    private static final Logger logger = LoggerFactory.getLogger(GenderController.class);

    @Autowired
    private GenderService genderService;

    @PostMapping
    @Operation(summary = "Create Gender", description = "Create a new gender option")
    public ResponseEntity<ApiResponse<Gender>> createGender(
            @Parameter(description = "Gender details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Creating gender: {}", createUpdateParameterDTO.getName());
        Gender gender = genderService.createGender(createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Gender created successfully", gender));
    }

    @GetMapping
    @Operation(summary = "Get All Genders", description = "Retrieve all gender options")
    public ResponseEntity<ApiResponse<List<Gender>>> getAllGenders() {
        List<Gender> genders = genderService.getAllGenders();
        return ResponseEntity.ok(new ApiResponse<>(true, "Genders retrieved successfully", genders));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Gender by ID", description = "Retrieve a gender by its ID")
    public ResponseEntity<ApiResponse<Gender>> getGenderById(
            @Parameter(description = "Gender ID", required = true) @PathVariable Long id) {
        Gender gender = genderService.getGenderById(id);
        if (gender != null) {
            return ResponseEntity.ok(new ApiResponse<>(true, "Gender retrieved successfully", gender));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Gender", description = "Update an existing gender option")
    public ResponseEntity<ApiResponse<Gender>> updateGender(
            @Parameter(description = "Gender ID", required = true) @PathVariable Long id,
            @Parameter(description = "Updated gender details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Updating gender with ID: {}", id);
        Gender updatedGender = genderService.updateGender(id, createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Gender updated successfully", updatedGender));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Gender", description = "Delete a gender option by ID")
    public ResponseEntity<ApiResponse<String>> deleteGender(
            @Parameter(description = "Gender ID", required = true) @PathVariable Long id) {
        logger.info("Deleting gender with ID: {}", id);
        genderService.deleteGender(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Gender deleted successfully", null));
    }
}
