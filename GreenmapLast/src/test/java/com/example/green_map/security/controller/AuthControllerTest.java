package com.example.green_map.security.controller;


import com.example.green_map.security.DTO.LoginRequest;
import com.example.green_map.security.DTO.RegisterRequest;
import com.example.green_map.security.record.LoginResponse;
import com.example.green_map.security.record.RegisterResponse;
import com.example.green_map.security.service.AuthService;
import com.example.green_map.security.service.TokenBlacklistService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private AuthService authService;

    @Mock
    private TokenBlacklistService tokenBlacklistService;

    @InjectMocks
    private AuthController authController;

    @Test
    void testRegister_ShouldReturnSuccessMessage() {
        // Given
        RegisterRequest request = new RegisterRequest();
        request.setUsername("testuser");
        request.setPassword("password");

        RegisterResponse expectedResponse = new RegisterResponse("testuser", "USER");


        given(authService.register(any(RegisterRequest.class))).willReturn(expectedResponse);

        // When
        ResponseEntity<RegisterResponse> response = authController.register(request);

        // Then
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());


        verify(authService).register(request);
    }

    @Test
    void testAuthenticate_ShouldReturnLoginResponse() {
        // Given
        LoginRequest request = new LoginRequest();
        request.setUsername("testuser");
        request.setPassword("password");

        LoginResponse mockResponse = new LoginResponse("testuser", "USER", "mock-jwt-token");

        given(authService.authenticate(any(LoginRequest.class))).willReturn(mockResponse);

        // When
        ResponseEntity<LoginResponse> response = authController.authenticate(request);

        // Then
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("testuser", response.getBody().username());
        assertEquals("USER", response.getBody().role());
        assertEquals("mock-jwt-token", response.getBody().token());

        verify(authService).authenticate(any(LoginRequest.class));
    }


    @Test
    void testLogout_ShouldRevokeTokenAndReturnSuccessMessage() {
        // Given
        String token = "mock-jwt-token";
        String authHeader = "Bearer " + token;

        // When
        ResponseEntity<String> response = authController.logout(authHeader);

        // Then
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Logged out successfully", response.getBody());
        verify(tokenBlacklistService).revokeToken(token);
    }

    @Test
    void testLogout_ShouldReturnBadRequestForInvalidHeader() {
        // Given
        String invalidAuthHeader = "InvalidHeader";

        // When
        ResponseEntity<String> response = authController.logout(invalidAuthHeader);

        // Then
        assertEquals(400, response.getStatusCodeValue());
        assertEquals("Invalid Authorization header.", response.getBody());
        verify(tokenBlacklistService, never()).revokeToken(any());
    }
}

