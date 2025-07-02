package com.spira.backend.controller;

import com.spira.backend.dto.ApiResponse;
import com.spira.backend.model.user.Role;
import com.spira.backend.service.RoleService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/role")
public class RoleController {

    @Autowired
    RoleService roleService;

    @GetMapping
    @Operation(summary = "Get all roles", description = "Fetches a list of all roles")
    public ResponseEntity<ApiResponse<List<Role>>> findAllRoles() {
        List<Role> roles = roleService.findAllRoles();
        return ResponseEntity.ok(new ApiResponse<>(true, "Roles fetched successfully", roles));
    }

}
