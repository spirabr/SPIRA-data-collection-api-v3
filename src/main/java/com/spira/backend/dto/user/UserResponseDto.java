package com.spira.backend.dto.user;

import com.spira.backend.model.user.Role;
import com.spira.backend.model.user.User;

import java.util.Set;

public record UserResponseDto(
    Long id,
    String email,
    String fullName,
    boolean active,
    Set<Role> roles
) {
    public static UserResponseDto fromUser(User user) {
        return new UserResponseDto(user.getId(), user.getEmail(), user.getFullName(), user.isActive(), user.getRoles());
    }
}