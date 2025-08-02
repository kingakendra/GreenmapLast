package com.example.green_map.security.service;

import com.example.green_map.security.exceptions.InvalidJwtTokenException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class JwtServiceTest {

    private JwtService jwtService;

    private final String secret = "my-test-secret-my-test-secret-my-test-secret";
    private final long expirationMs = 36000000L;

    @BeforeEach
    void setUp() throws Exception {
        jwtService = new JwtService();

        Field secretField = JwtService.class.getDeclaredField("secret");
        secretField.setAccessible(true);
        secretField.set(jwtService, secret);

        Field expirationField = JwtService.class.getDeclaredField("jwtExpirationMs");
        expirationField.setAccessible(true);
        expirationField.set(jwtService, expirationMs);
    }

    @Test
    void testGenerateAndValidateToken() {
        // Given
        UserDetails user = new User("testuser", "password", List.of(() -> "ROLE_USER"));

        // When
        String token = jwtService.generateToken(user);
        String username = jwtService.extractUsername(token);
        boolean isValid = jwtService.isTokenValid(token, user);

        // Then
        assertNotNull(token);
        assertEquals("testuser", username);
        assertTrue(isValid);
    }

    @Test
    void testInvalidTokenThrowsCustomException() {
        // Given
        String fakeToken = "invalid.token.value";

        // Then
        assertThrows(InvalidJwtTokenException.class, () -> jwtService.extractUsername(fakeToken));
    }

    @Test
    void testTokenIsInvalidWhenExpired() {
        // Given
        UserDetails user = new User("testuser", "password", List.of(() -> "ROLE_USER"));


        String expiredToken = Jwts.builder()
                .setSubject(user.getUsername())
                .claim("role", "USER")
                .setIssuedAt(new Date(System.currentTimeMillis() - 1000 * 60 * 60))
                .setExpiration(new Date(System.currentTimeMillis() - 1000)) // expired 1s ago
                .signWith(
                        Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)),
                        SignatureAlgorithm.HS256
                )
                .compact();

        // When + Then
        assertThrows(InvalidJwtTokenException.class, () -> jwtService.isTokenValid(expiredToken, user));
    }

    @Test
    void testTokenIsInvalidWhenUsernameDoesNotMatch() {
        // Given
        UserDetails user1 = new User("testuser1", "password", List.of(() -> "ROLE_USER"));
        UserDetails user2 = new User("testuser2", "password", List.of(() -> "ROLE_USER"));

        String token = jwtService.generateToken(user1);

        // When + Then
        assertFalse(jwtService.isTokenValid(token, user2));
    }

    @Test
    void testTokenIsInvalidWhenRoleDoesNotMatch() {
        // Given
        UserDetails user1 = new User("testuser", "password", List.of(() -> "ROLE_USER"));
        UserDetails userWithDifferentRole = new User("testuser", "password", List.of(() -> "ROLE_ADMIN"));

        String token = jwtService.generateToken(user1);

        // When + Then
        assertFalse(jwtService.isTokenValid(token, userWithDifferentRole));
    }
}
