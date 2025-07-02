package com.spira.backend.controller;

import com.spira.backend.dto.ApiResponse;
import com.spira.backend.dto.auth.LoginRequestDTO;
import com.spira.backend.dto.auth.LoginResponseDTO;
import com.spira.backend.model.user.User;
import com.spira.backend.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "Login", description = "Authenticate user and return a JWT token")
    public ResponseEntity<ApiResponse<LoginResponseDTO>> login(
            @Parameter(description = "Login request details", required = true) @RequestBody LoginRequestDTO loginRequestDTO) {
        logger.info("Login attempt for user: {}", loginRequestDTO.username());
        LoginResponseDTO loginResponse = authService.login(loginRequestDTO.username(), loginRequestDTO.password());
        logger.info("Login successful for user: {}", loginRequestDTO.username());
        return ResponseEntity.ok(new ApiResponse<>(true, "Login successful", loginResponse));
    }

    @PostMapping("/logout")
    @Operation(summary = "Logout", description = "Logout the user and invalidate the session")
    public ResponseEntity<ApiResponse<String>> logout(
            @Parameter(description = "Authenticated user", required = true) @AuthenticationPrincipal User user) {
        logger.info("Logout attempt for user: {}", user.getUsername());
        authService.logout(user);
        logger.info("User logged out successfully: {}", user.getUsername());
        return ResponseEntity.ok(new ApiResponse<>(true, "User logged out successfully", null));
    }

}
