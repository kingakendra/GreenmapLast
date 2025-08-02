package com.example.green_map.mapper;

import com.example.green_map.security.DTO.UserDTO;
import com.example.green_map.security.entity.User;
import com.example.green_map.security.enums.Role;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserMapperImplTest {

    private UserMapperImpl mapper;

    @BeforeEach
    void setUp() {
        mapper = new UserMapperImpl();
    }

    @Test
    void givenUserDTO_whenToEntity_thenMapsCorrectly() {
        // Given
        UserDTO dto = new UserDTO();
        dto.setEmail("test@example.com");
        dto.setRole(Role.USER);

        // When
        User user = mapper.toEntity(dto);

        // Then
        assertNotNull(user);
        assertEquals("test@example.com", user.getUsername());
        assertEquals(Role.USER, user.getRole());
    }

    @Test
    void givenNullUserDTO_whenToEntity_thenReturnsNull() {
        // Given
        UserDTO dto = null;

        // When
        User user = mapper.toEntity(dto);

        // Then
        assertNull(user);
    }

    @Test
    void givenUserEntity_whenToResponse_thenMapsCorrectly() {
        // Given
        User user = new User();
        user.setUsername("admin@example.com");
        user.setRole(Role.ADMIN);

        // When
        UserDTO dto = mapper.toResponse(user);

        // Then
        assertNotNull(dto);
        assertEquals("admin@example.com", dto.getEmail());
        assertEquals(Role.ADMIN, dto.getRole());
    }

    @Test
    void givenNullEntity_whenToResponse_thenReturnsNull() {
        // Given
        User user = null;

        // When
        UserDTO dto = mapper.toResponse(user);

        // Then
        assertNull(dto);
    }

    @Test
    void givenValidEntityAndDTO_whenUpdateEntityFromDto_thenUpdatesRole() {
        // Given
        User user = new User();
        user.setUsername("test@example.com");
        user.setRole(Role.USER);

        UserDTO dto = new UserDTO();
        dto.setRole(Role.ADMIN);

        // When
        mapper.updateEntityFromDto(user, dto);

        // Then
        assertEquals(Role.ADMIN, user.getRole());
    }

    @Test
    void givenNullEntityOrDTO_whenUpdateEntityFromDto_thenDoesNothing() {
        // Given
        User user = new User();
        user.setRole(Role.USER);

        // When
        mapper.updateEntityFromDto(null, new UserDTO());
        mapper.updateEntityFromDto(user, null);

        // Then
        assertEquals(Role.USER, user.getRole());
    }
}
