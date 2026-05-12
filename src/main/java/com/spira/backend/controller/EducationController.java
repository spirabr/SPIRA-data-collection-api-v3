package com.spira.backend.controller;

import com.spira.backend.dto.ApiResponse;
import com.spira.backend.model.education.Education;
import com.spira.backend.service.EducationService;
import com.spira.backend.service.impl.EducationServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/educations")
public class EducationController {

    @Autowired
    private EducationService educationService;

    @GetMapping
    @Operation(summary = "Get All Education Levels", description = "Retrieve all educational options")
    public ResponseEntity<ApiResponse<List<Education>>> getAllEducations(){
        List<Education> educations = educationService.getAllEducations();
        return ResponseEntity.ok(new ApiResponse<>(true, "Education retrieved successfully", educations));
    }

}
