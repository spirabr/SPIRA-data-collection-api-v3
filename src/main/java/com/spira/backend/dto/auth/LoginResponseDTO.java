package com.spira.backend.dto.auth;

import com.spira.backend.dto.user.UserResponseDto;

public record LoginResponseDTO(String token, UserResponseDto user) {
}