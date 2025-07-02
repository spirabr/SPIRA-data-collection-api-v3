package com.spira.backend.repository;

import com.spira.backend.model.token.JwtToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JwtTokenRepository extends JpaRepository<JwtToken, Long> {
    List<JwtToken> findByUserId(Long userId);
    List<JwtToken> findByToken(String token);
}
