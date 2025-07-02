package com.spira.backend.controller;

import com.spira.backend.dto.ApiResponse;
import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.model.collect.CollectionSite;
import com.spira.backend.service.CollectionSiteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/collection-sites")
public class CollectionSiteController {
    private static final Logger logger = LoggerFactory.getLogger(CollectionSiteController.class);

    @Autowired
    private CollectionSiteService collectionSiteService;

    @PostMapping
    @Operation(summary = "Create Collection Site", description = "Create a new collection site")
    public ResponseEntity<ApiResponse<CollectionSite>> createCollectionSite(
            @Parameter(description = "Collection site details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Creating collection site: {}", createUpdateParameterDTO.getName());
        CollectionSite collectionSite = collectionSiteService.createCollectionSite(createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Collection site created successfully", collectionSite));
    }

    @GetMapping
    @Operation(summary = "Get All Collection Sites", description = "Retrieve all collection sites")
    public ResponseEntity<ApiResponse<List<CollectionSite>>> getAllCollectionSites() {
        List<CollectionSite> collectionSites = collectionSiteService.getAllCollectionSites();
        return ResponseEntity.ok(new ApiResponse<>(true, "Collection sites retrieved successfully", collectionSites));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Collection Site by ID", description = "Retrieve a collection site by its ID")
    public ResponseEntity<ApiResponse<CollectionSite>> getCollectionSiteById(
            @Parameter(description = "Collection site ID", required = true) @PathVariable Long id) {
        CollectionSite collectionSite = collectionSiteService.getCollectionSiteById(id);
        if (collectionSite != null) {
            return ResponseEntity.ok(new ApiResponse<>(true, "Collection site retrieved successfully", collectionSite));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Collection Site", description = "Update an existing collection site")
    public ResponseEntity<ApiResponse<CollectionSite>> updateCollectionSite(
            @Parameter(description = "Collection site ID", required = true) @PathVariable Long id,
            @Parameter(description = "Updated collection site details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Updating collection site with ID: {}", id);
        CollectionSite updatedCollectionSite = collectionSiteService.updateCollectionSite(id, createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Collection site updated successfully", updatedCollectionSite));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Collection Site", description = "Delete a collection site by ID")
    public ResponseEntity<ApiResponse<String>> deleteCollectionSite(
            @Parameter(description = "Collection site ID", required = true) @PathVariable Long id) {
        logger.info("Deleting collection site with ID: {}", id);
        collectionSiteService.deleteCollectionSite(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Collection site deleted successfully", null));
    }
}