package com.spira.backend.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record CreateUserDto(
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be a valid email address")
    @Size(min = 5, max = 100, message = "Email must be between 5 and 100 characters")
    String email,

    // Obrigatório para criação de usuário
    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 100, message = "Password must be between 6 and 100 characters")
    String password,

    @NotBlank(message = "Full name is required")
    @Size(min = 3, max = 100, message = "Username must be between 3 and 50 characters")
    String fullName,

    Set<Long> roleIds

) {}
