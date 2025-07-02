package com.spira.backend.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserUpdateDto(
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be a valid email address")
    @Size(min = 5, max = 100, message = "Email must be between 5 and 100 characters")
    String email,

    // Opcional para adição de usuário
    // Quando não passado, a senha não será alterada
    @Size(min = 6, max = 100, message = "Password must be between 6 and 100 characters")
    String password,

    @NotBlank(message = "Full name is required")
    @Size(min = 3, max = 100, message = "Username must be between 3 and 50 characters")
    String fullName

) {}
