package com.spira.backend.controller;

import com.spira.backend.dto.ApiResponse;
import com.spira.backend.dto.user.CreateUserDto;
import com.spira.backend.dto.user.UserResponseDto;
import com.spira.backend.dto.user.UserUpdateDto;
import com.spira.backend.model.user.User;
import com.spira.backend.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    @Operation(summary = "Register a new user", description = "Creates a new user with the provided details")
    public ResponseEntity<ApiResponse<UserResponseDto>> registerUser(@RequestBody @Valid CreateUserDto userDto) {
        User newUser = userService.createUser(userDto);
        return ResponseEntity.ok(new ApiResponse<>(true, "User created successfully", UserResponseDto.fromUser(newUser)));
    }

    @GetMapping
    @Operation(summary = "List users", description = "Fetches a list of users with optional role filter and pagination")
    public ResponseEntity<ApiResponse<Page<UserResponseDto>>> listUsers(
        @RequestParam(value = "role", required = false) String authority,
        @RequestParam(value = "page", defaultValue = "0") int page,
        @RequestParam(value = "size", defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<UserResponseDto> users = (authority != null && !authority.isEmpty())
            ? userService.getUsersByRole(authority, pageable)
            : userService.getAllUsers(pageable);
        return ResponseEntity.ok(new ApiResponse<>(true, "Users fetched successfully", users));
    }

    @PatchMapping("/{userId}/activate")
    @Operation(summary = "Update user activation", description = "Activates or deactivates a user")
    public ResponseEntity<ApiResponse<UserResponseDto>> updateUserActivation(@PathVariable Long userId, @RequestParam boolean active) {
        User updatedUser = userService.updateUserActivation(userId, active);
        return ResponseEntity.ok(new ApiResponse<>(true, "User activation updated successfully", UserResponseDto.fromUser(updatedUser)));
    }

    @GetMapping("/me")
    @Operation(summary = "Get current user", description = "Fetches details of the currently authenticated user")
    public ResponseEntity<ApiResponse<UserResponseDto>> getCurrentUser(@AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(new ApiResponse<>(true, "User fetched successfully", UserResponseDto.fromUser(currentUser)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update user details", description = "Updates the details of an existing user")
    public ResponseEntity<ApiResponse<UserResponseDto>> updateUser(@PathVariable Long id, @RequestBody @Valid UserUpdateDto userUpdateDto) {
        User updatedUser = userService.updateUser(id, userUpdateDto);
        return ResponseEntity.ok(new ApiResponse<>(true, "User updated successfully", UserResponseDto.fromUser(updatedUser)));
    }

}
