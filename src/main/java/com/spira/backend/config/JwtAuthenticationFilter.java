package com.spira.backend.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.spira.backend.dto.ApiResponse;
import com.spira.backend.exception.InvalidTokenException;
import com.spira.backend.model.token.JwtToken;
import com.spira.backend.repository.JwtTokenRepository;
import com.spira.backend.service.JwtTokenService;
import com.spira.backend.service.impl.UserDetailsServiceImpl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    @Autowired
    private JwtTokenService jwtTokenService;

    @Autowired
    private UserDetailsServiceImpl userDetailsServiceImpl;

    @Autowired
    private JwtTokenRepository jwtTokenRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            var tokenJWT = getJwtFromRequest(request);

            if (tokenJWT != null) {
                logger.info("JWT token found: {}", tokenJWT);
                String subject = jwtTokenService.validateAndGetSubject(tokenJWT);
                logger.info("JWT token validated, subject: {}", subject);
                List<JwtToken> tokenOpt = jwtTokenRepository.findByToken(tokenJWT);
                if (tokenOpt.isEmpty()) {
                    logger.error("Invalid token: {}", tokenJWT);
                    throw new InvalidTokenException("Not valid token");
                }

                UserDetails user = userDetailsServiceImpl.loadUserByUsername(subject);
                logger.info("User loaded: {}", user.getUsername());

                // Verifica se o usuário está ativo
                if (!user.isEnabled()) {
                    logger.error("User is disabled: {}", user.getUsername());
                    throw new DisabledException("User is disabled");
                }

                Authentication authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authentication);
                logger.info("User authenticated: {}", user.getUsername());
            }

            filterChain.doFilter(request, response);
        } catch (Exception ex) {
            logger.error("Error during authentication: {}", ex.getMessage());
            ApiResponse<String> apiResponse = new ApiResponse<>(false, ex.getMessage(), null);
            writeErrorResponse(response, apiResponse, HttpStatus.BAD_REQUEST);
        }
    }

    private void writeErrorResponse(HttpServletResponse response, ApiResponse<String> apiResponse, HttpStatus status) throws IOException {
        response.setStatus(status.value());
        response.setContentType("application/json");
        ObjectMapper mapper = new ObjectMapper();
        response.getWriter().write(mapper.writeValueAsString(apiResponse));
    }

    private String getJwtFromRequest(HttpServletRequest request) {
        var authorizationHeader = request.getHeader("Authorization");
        if (authorizationHeader != null) {
            return authorizationHeader.replace("Bearer ", "");
        }
        return null;
    }
}