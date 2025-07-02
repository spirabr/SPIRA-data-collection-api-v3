package com.spira.backend.service;

import com.spira.backend.dto.user.CreateUserDto;
import com.spira.backend.dto.user.UserResponseDto;
import com.spira.backend.dto.user.UserUpdateDto;
import com.spira.backend.exception.ResourceConflictException;
import com.spira.backend.exception.ResourceNotFoundException;
import com.spira.backend.model.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    User createUser(CreateUserDto userDto) throws ResourceConflictException;
    Page<UserResponseDto> getUsersByRole(String authority, Pageable pageable);
    Page<UserResponseDto> getAllUsers(Pageable pageable);
    User updateUserActivation(Long userId, boolean isActive) throws ResourceNotFoundException;
    User updateUser(Long userId, UserUpdateDto userUpdateDto) throws ResourceNotFoundException;
}
