package com.spira.backend.service;

import com.spira.backend.model.user.User;

public interface JwtTokenService {
    void storeToken(String token, User user);
    void invalidateUserTokens(Long userId);
    String createAccessToken(User user);
    String validateAndGetSubject(String token);
}