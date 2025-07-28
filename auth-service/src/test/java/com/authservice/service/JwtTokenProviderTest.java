package com.authservice.service;

import com.authservice.entity.User;
import com.authservice.enums.RoleEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class JwtTokenProviderTest {

    private JwtTokenProvider jwtTokenProvider;

    // Utilise les mêmes valeurs que dans application.properties pour le test
    private final String secret = "MaSuperSecretKeyChangeMe";
    private final long expiration = 3600000; // 1h

    @BeforeEach
    void setUp() {
        jwtTokenProvider = new JwtTokenProvider();
        // Injecte les valeurs avec ReflectionTestUtils car @Value ne fonctionne pas en test unitaire sans Spring context
        ReflectionTestUtils.setField(jwtTokenProvider, "jwtSecret", secret);
        ReflectionTestUtils.setField(jwtTokenProvider, "jwtExpirationMs", expiration);
    }

    @Test
    void generateToken_shouldProduceValidToken() {
        User user = new User("testuser", "pass", "test@mail.com", RoleEnum.CLIENT);
        String token = jwtTokenProvider.generateToken(user);

        assertNotNull(token);
        assertTrue(token.length() > 20);
    }

    @Test
    void getUsernameFromToken_shouldExtractUsername() {
        User user = new User("testuser", "pass", "test@mail.com", RoleEnum.CLIENT);
        String token = jwtTokenProvider.generateToken(user);

        String username = jwtTokenProvider.getUsernameFromToken(token);

        assertEquals("testuser", username);
    }

    @Test
    void validateToken_shouldReturnTrueForValidToken() {
        User user = new User("testuser", "pass", "test@mail.com", RoleEnum.CLIENT);
        String token = jwtTokenProvider.generateToken(user);

        boolean valid = jwtTokenProvider.validateToken(token);

        assertTrue(valid);
    }

    @Test
    void validateToken_shouldReturnFalseForInvalidToken() {
        String fakeToken = "invalid.jwt.token";
        boolean valid = jwtTokenProvider.validateToken(fakeToken);

        assertFalse(valid);
    }

    @Test
    void validateToken_shouldReturnFalseForExpiredToken() throws InterruptedException {
        // Crée un provider avec une expiration très courte
        JwtTokenProvider shortJwtTokenProvider = new JwtTokenProvider();
        ReflectionTestUtils.setField(shortJwtTokenProvider, "jwtSecret", secret);
        ReflectionTestUtils.setField(shortJwtTokenProvider, "jwtExpirationMs", 1); // 1 ms

        User user = new User("testuser", "pass", "test@mail.com", RoleEnum.CLIENT);
        String token = shortJwtTokenProvider.generateToken(user);

        Thread.sleep(5); // attendre que le token expire

        boolean valid = shortJwtTokenProvider.validateToken(token);

        assertFalse(valid);
    }
}