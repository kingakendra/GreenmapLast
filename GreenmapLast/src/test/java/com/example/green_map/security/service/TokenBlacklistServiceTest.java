package com.example.green_map.security.service;


import com.example.green_map.security.repository.RevokedTokenRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TokenBlacklistServiceTest {

    @Mock
    private RevokedTokenRepository revokedTokenRepository;

    @InjectMocks
    private TokenBlacklistService tokenBlacklistService;


    @Test
    void givenNewToken_whenRevokeToken_thenTokenIsSaved() {
        // Given
        String token = "new.jwt.token";
        when(revokedTokenRepository.existsByToken(token)).thenReturn(false);

        // When
        tokenBlacklistService.revokeToken(token);

        // Then
        verify(revokedTokenRepository).save(argThat(revokedToken ->
                revokedToken.getToken().equals(token) && revokedToken.getRevokedAt() != null
        ));
    }

    @Test
    void givenExistingToken_whenRevokeToken_thenSaveNotCalled() {
        // Given
        String token = "existing.jwt.token";
        when(revokedTokenRepository.existsByToken(token)).thenReturn(true);

        // When
        tokenBlacklistService.revokeToken(token);

        // Then
        verify(revokedTokenRepository, never()).save(any());
    }

    @Test
    void givenToken_whenIsTokenRevoked_thenReturnTrueIfExists() {
        // Given
        String token = "revoked.jwt.token";
        when(revokedTokenRepository.existsByToken(token)).thenReturn(true);

        // When
        boolean revoked = tokenBlacklistService.isTokenRevoked(token);

        // Then
        assertTrue(revoked);
    }

    @Test
    void givenToken_whenIsTokenRevoked_thenReturnFalseIfNotExists() {
        // Given
        String token = "valid.jwt.token";
        when(revokedTokenRepository.existsByToken(token)).thenReturn(false);

        // When
        boolean revoked = tokenBlacklistService.isTokenRevoked(token);

        // Then
        assertFalse(revoked);
    }
}

