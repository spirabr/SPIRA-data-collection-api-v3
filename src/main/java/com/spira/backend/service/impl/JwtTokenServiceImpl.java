package com.spira.backend.service.impl;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.spira.backend.exception.InvalidTokenException;
import com.spira.backend.model.token.JwtToken;
import com.spira.backend.model.user.User;
import com.spira.backend.repository.JwtTokenRepository;
import com.spira.backend.repository.UserRepository;
import com.spira.backend.service.JwtTokenService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

@Service
public class JwtTokenServiceImpl implements JwtTokenService {

    private static final Logger logger = LoggerFactory.getLogger(JwtTokenServiceImpl.class);

    @Value("${api.security.token.secret}")
    private String secret;

    @Value("${api.security.token.issuer}")
    private String issuer;

    @Autowired
    private JwtTokenRepository jwtTokenRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public String createAccessToken(User user) {
        try {
            var algorithm = Algorithm.HMAC256(secret);
            String token = JWT.create()
                    .withIssuer(issuer)
                    .withSubject(user.getEmail())
                    .withIssuedAt(getTime(0L))
                    .sign(algorithm);
            logger.debug("Token JWT criado com sucesso para o usuário: {}", user.getEmail());
            return token;
        } catch (JWTCreationException exception) {
            logger.error("Erro ao criar o token JWT para o usuário: {}", user.getEmail(), exception);
            throw new InvalidTokenException("Erro ao gerar o token JWT");
        }
    }

    @Override
    public String validateAndGetSubject(String tokenJWT) {
        logger.debug("Iniciando a validação do token JWT.");

        if (tokenJWT == null || tokenJWT.isEmpty()) {
            logger.warn("O token JWT fornecido é nulo ou vazio.");
            throw new InvalidTokenException("O token JWT não pode ser nulo ou vazio.");
        }

        logger.debug("Token JWT recebido para validação.");
        logger.debug("Usando a chave secreta para validação.");
        logger.debug("Usando o emissor para validação: {}", issuer);

        try {
            var algorithm = Algorithm.HMAC256(secret);
            var verifier = JWT.require(algorithm)
                    .withIssuer(issuer)
                    .build();

            logger.debug("Verificando o token JWT.");
            var decodedJWT = verifier.verify(tokenJWT);
            String subject = decodedJWT.getSubject();
            logger.debug("Token JWT validado com sucesso. Subject: {}", subject);
            return subject;
        } catch (JWTVerificationException exception) {
            logger.error("Falha na validação do token JWT: {}", exception.getMessage(), exception);
            throw new InvalidTokenException("Token JWT inválido ou expirado.");
        }
    }

    private Instant getTime(Long plusMinutes) {
        return LocalDateTime.now().plusMinutes(plusMinutes).toInstant(ZoneOffset.of("-03:00"));
    }

    @Override
    public void storeToken(String token, User user) {
        logger.debug("Iniciando o armazenamento do token JWT para o usuário: {}", user.getEmail());

        invalidateUserTokens(user.getId());

        JwtToken jwtToken = new JwtToken();
        jwtToken.setUser(user);
        jwtToken.setToken(token);
        jwtTokenRepository.save(jwtToken);
        logger.debug("Token JWT armazenado com sucesso para o usuário: {}", user.getEmail());
    }

    @Override
    public void invalidateUserTokens(Long userId) {
        logger.debug("Iniciando a invalidação dos tokens antigos para o usuário com ID: {}", userId);

        List<JwtToken> tokens = jwtTokenRepository.findByUserId(userId);
        tokens.forEach(token -> {
            jwtTokenRepository.delete(token);
            logger.debug("Token JWT invalidado: {}", token.getToken());
        });

        logger.debug("Tokens antigos invalidados para o usuário com ID: {}", userId);
    }
}
