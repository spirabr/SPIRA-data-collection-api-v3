package com.spira.backend.service;

import com.spira.backend.dto.auth.LoginResponseDTO;
import com.spira.backend.model.user.User;

public interface AuthService {
    LoginResponseDTO login(String username, String password);
    void logout(User user);
}