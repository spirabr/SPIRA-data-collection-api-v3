package com.spira.backend.service;

import com.spira.backend.dto.auth.LoginResponseDTO;
import com.spira.backend.dto.user.UserResponseDto;
import com.spira.backend.model.user.User;
import com.spira.backend.repository.UserRepository;
import com.spira.backend.service.JwtTokenService;
import com.spira.backend.service.impl.AuthServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class AuthServiceImplTest {

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private UserRepository userRepository;

    @Mock
    private JwtTokenService jwtTokenService;

    @InjectMocks
    private AuthServiceImpl authService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testLogin() {
        String username = "user@example.com";
        String password = "password";
        String tokenJWT = "mockToken";

        User user = new User();
        user.setId(1L);
        user.setEmail(username);

        Authentication authentication = mock(Authentication.class);
        when(authentication.getPrincipal()).thenReturn(user);
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class))).thenReturn(authentication);

        UserResponseDto userResponseDto = UserResponseDto.fromUser(user);
        when(jwtTokenService.createAccessToken(user)).thenReturn(tokenJWT);
        doNothing().when(jwtTokenService).storeToken(tokenJWT, user);

        LoginResponseDTO response = authService.login(username, password);

        assertEquals(tokenJWT, response.token());
        assertEquals(userResponseDto, response.user());

        verify(authenticationManager, times(1)).authenticate(any(UsernamePasswordAuthenticationToken.class));
        verify(jwtTokenService, times(1)).createAccessToken(user);
        verify(jwtTokenService, times(1)).storeToken(tokenJWT, user);
    }

    @Test
    public void testLogout() {
        User user = new User();
        user.setId(1L);

        authService.logout(user);

        verify(jwtTokenService, times(1)).invalidateUserTokens(user.getId());
    }
}