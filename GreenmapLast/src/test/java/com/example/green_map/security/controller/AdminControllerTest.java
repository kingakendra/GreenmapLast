package com.example.green_map.security.controller;


import com.example.green_map.security.enums.Role;
import com.example.green_map.security.service.AuthService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class AdminControllerTest {

    @Mock
    private AuthService authService;

    @InjectMocks
    private AdminController adminController;

    @Test
    void testUpdateUserRole_ShouldReturnSuccessMessage() {
        // Given
        Long userId = 1L;
        Role newRole = Role.ADMIN;

        // When
        ResponseEntity<String> response = adminController.updateUserRole(userId, newRole);

        // Then
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("User role updated to: ADMIN", response.getBody());

        verify(authService).updateUserRole(userId, newRole);
    }
}

