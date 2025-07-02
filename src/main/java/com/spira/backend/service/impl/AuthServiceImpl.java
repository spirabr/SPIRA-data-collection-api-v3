package com.spira.backend.service.impl;

import com.spira.backend.dto.auth.LoginResponseDTO;
import com.spira.backend.dto.user.UserResponseDto;
import com.spira.backend.model.user.User;
import com.spira.backend.repository.UserRepository;
import com.spira.backend.service.AuthService;
import com.spira.backend.service.JwtTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtTokenService jwtTokenService;

    @Override
    public LoginResponseDTO login(String username, String password) {
        Authentication authenticationToken = new UsernamePasswordAuthenticationToken(username, password);
        Authentication authentication = authenticationManager.authenticate(authenticationToken);
        User user = (User) authentication.getPrincipal();

        UserResponseDto userResponseDto = UserResponseDto.fromUser(user);

        String tokenJWT = jwtTokenService.createAccessToken(user);

        jwtTokenService.storeToken(tokenJWT, user);

        return new LoginResponseDTO(tokenJWT, userResponseDto);
    }

    @Override
    public void logout(User user) {
        jwtTokenService.invalidateUserTokens(user.getId());
    }
}