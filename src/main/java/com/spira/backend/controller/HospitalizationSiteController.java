package com.spira.backend.controller;

import com.spira.backend.dto.ApiResponse;
import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.model.hospitalization.HospitalizationSite;
import com.spira.backend.service.HospitalizationSiteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hospitalization-sites")
public class HospitalizationSiteController {
    private static final Logger logger = LoggerFactory.getLogger(HospitalizationSiteController.class);

    @Autowired
    private HospitalizationSiteService hospitalizationSiteService;

    @PostMapping
    @Operation(summary = "Create Hospitalization Site", description = "Create a new hospitalization site")
    public ResponseEntity<ApiResponse<HospitalizationSite>> createHospitalizationSite(
            @Parameter(description = "Hospitalization site details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Creating hospitalization site: {}", createUpdateParameterDTO.getName());
        HospitalizationSite hospitalizationSite = hospitalizationSiteService.createHospitalizationSite(createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Hospitalization site created successfully", hospitalizationSite));
    }

    @GetMapping
    @Operation(summary = "Get All Hospitalization Sites", description = "Retrieve all hospitalization sites")
    public ResponseEntity<ApiResponse<List<HospitalizationSite>>> getAllHospitalizationSites() {
        List<HospitalizationSite> hospitalizationSites = hospitalizationSiteService.getAllHospitalizationSites();
        return ResponseEntity.ok(new ApiResponse<>(true, "Hospitalization sites retrieved successfully", hospitalizationSites));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Hospitalization Site by ID", description = "Retrieve a hospitalization site by its ID")
    public ResponseEntity<ApiResponse<HospitalizationSite>> getHospitalizationSiteById(
            @Parameter(description = "Hospitalization site ID", required = true) @PathVariable Long id) {
        HospitalizationSite hospitalizationSite = hospitalizationSiteService.getHospitalizationSiteById(id);
        if (hospitalizationSite != null) {
            return ResponseEntity.ok(new ApiResponse<>(true, "Hospitalization site retrieved successfully", hospitalizationSite));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Hospitalization Site", description = "Update an existing hospitalization site")
    public ResponseEntity<ApiResponse<HospitalizationSite>> updateHospitalizationSite(
            @Parameter(description = "Hospitalization site ID", required = true) @PathVariable Long id,
            @Parameter(description = "Updated hospitalization site details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Updating hospitalization site with ID: {}", id);
        HospitalizationSite updatedHospitalizationSite = hospitalizationSiteService.updateHospitalizationSite(id, createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Hospitalization site updated successfully", updatedHospitalizationSite));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Hospitalization Site", description = "Delete a hospitalization site by ID")
    public ResponseEntity<ApiResponse<String>> deleteHospitalizationSite(
            @Parameter(description = "Hospitalization site ID", required = true) @PathVariable Long id) {
        logger.info("Deleting hospitalization site with ID: {}", id);
        hospitalizationSiteService.deleteHospitalizationSite(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Hospitalization site deleted successfully", null));
    }
}