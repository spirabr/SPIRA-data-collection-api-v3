package com.spira.backend.service.impl;

import com.spira.backend.dto.user.CreateUserDto;
import com.spira.backend.dto.user.UserResponseDto;
import com.spira.backend.dto.user.UserUpdateDto;
import com.spira.backend.exception.ResourceConflictException;
import com.spira.backend.exception.ResourceNotFoundException;
import com.spira.backend.model.user.Role;
import com.spira.backend.model.user.User;
import com.spira.backend.repository.RoleRepository;
import com.spira.backend.repository.UserRepository;
import com.spira.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    @Override
    public User createUser(CreateUserDto userDto) {
        if (userRepository.existsByEmail(userDto.email())) {
            throw new ResourceConflictException("Email already in use");
        }

        User newUser = new User();
        newUser.setEmail(userDto.email());
        newUser.setPassword(passwordEncoder.encode(userDto.password()));
        newUser.setFullName(userDto.fullName());

        // Buscar e definir roles com base nos IDs
        Set<Role> userRoles = userDto.roleIds().stream()
            .map(roleId -> roleRepository.findById(roleId)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + roleId)))
            .collect(Collectors.toSet());
        newUser.setRoles(userRoles);

        return userRepository.save(newUser);
    }

    @Override
    public Page<UserResponseDto> getUsersByRole(String authority, Pageable pageable) {
        Page<User> userPage = userRepository.findByRole(authority, pageable);
        return userPage.map(UserResponseDto::fromUser);
    }

    @Override
    public Page<UserResponseDto> getAllUsers(Pageable pageable) {
        Page<User> userPage = userRepository.findAll(pageable);
        return userPage.map(UserResponseDto::fromUser);
    }

    @Override
    public User updateUserActivation(Long userId, boolean isActive) throws ResourceNotFoundException {
        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isEmpty()) {
            throw new ResourceNotFoundException("User not found");
        }
        User user = userOptional.get();
        user.setActive(isActive);
        return userRepository.save(user);
    }

    @Override
    public User updateUser(Long userId, UserUpdateDto userUpdateDto) {
        User existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        existingUser.setFullName(userUpdateDto.fullName());
        existingUser.setEmail(userUpdateDto.email());

        if (userUpdateDto.password() != null && !userUpdateDto.password().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(userUpdateDto.password()));
        }

        return userRepository.save(existingUser);
    }

}
