package com.spira.backend.controller;

import com.spira.backend.dto.ApiResponse;
import com.spira.backend.dto.parameter.CreateUpdateParameterDTO;
import com.spira.backend.model.nicotine.NicotineQuantity;
import com.spira.backend.service.NicotineQuantityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/nicotine-quantities")
public class NicotineQuantityController {
    private static final Logger logger = LoggerFactory.getLogger(NicotineQuantityController.class);

    @Autowired
    private NicotineQuantityService nicotineQuantityService;

    @PostMapping
    @Operation(summary = "Create Nicotine Quantity", description = "Create a new nicotine quantity")
    public ResponseEntity<ApiResponse<NicotineQuantity>> createNicotineQuantity(
            @Parameter(description = "Nicotine quantity details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Creating nicotine quantity: {}", createUpdateParameterDTO.getName());
        NicotineQuantity nicotineQuantity = nicotineQuantityService.createNicotineQuantity(createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Nicotine quantity created successfully", nicotineQuantity));
    }

    @GetMapping
    @Operation(summary = "Get All Nicotine Quantities", description = "Retrieve all nicotine quantities")
    public ResponseEntity<ApiResponse<List<NicotineQuantity>>> getAllNicotineQuantities() {
        List<NicotineQuantity> nicotineQuantities = nicotineQuantityService.getAllNicotineQuantities();
        return ResponseEntity.ok(new ApiResponse<>(true, "Nicotine quantities retrieved successfully", nicotineQuantities));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Nicotine Quantity by ID", description = "Retrieve a nicotine quantity by its ID")
    public ResponseEntity<ApiResponse<NicotineQuantity>> getNicotineQuantityById(
            @Parameter(description = "Nicotine quantity ID", required = true) @PathVariable Long id) {
        NicotineQuantity nicotineQuantity = nicotineQuantityService.getNicotineQuantityById(id);
        if (nicotineQuantity != null) {
            return ResponseEntity.ok(new ApiResponse<>(true, "Nicotine quantity retrieved successfully", nicotineQuantity));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Nicotine Quantity", description = "Update an existing nicotine quantity")
    public ResponseEntity<ApiResponse<NicotineQuantity>> updateNicotineQuantity(
            @Parameter(description = "Nicotine quantity ID", required = true) @PathVariable Long id,
            @Parameter(description = "Updated nicotine quantity details", required = true) @RequestBody CreateUpdateParameterDTO createUpdateParameterDTO) {
        logger.info("Updating nicotine quantity with ID: {}", id);
        NicotineQuantity updatedNicotineQuantity = nicotineQuantityService.updateNicotineQuantity(id, createUpdateParameterDTO);
        return ResponseEntity.ok(new ApiResponse<>(true, "Nicotine quantity updated successfully", updatedNicotineQuantity));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Nicotine Quantity", description = "Delete a nicotine quantity by ID")
    public ResponseEntity<ApiResponse<String>> deleteNicotineQuantity(
            @Parameter(description = "Nicotine quantity ID", required = true) @PathVariable Long id) {
        logger.info("Deleting nicotine quantity with ID: {}", id);
        nicotineQuantityService.deleteNicotineQuantity(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Nicotine quantity deleted successfully", null));
    }
}