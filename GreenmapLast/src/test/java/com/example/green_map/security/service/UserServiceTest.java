package com.example.green_map.security.service;

import com.example.green_map.mapper.UserMapper;
import com.example.green_map.security.DTO.UserDTO;
import com.example.green_map.security.entity.User;
import com.example.green_map.security.enums.Role;
import com.example.green_map.security.exceptions.UserNotFoundException;
import com.example.green_map.security.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserService userService;

    private User testUser;
    private UserDTO testUserDTO;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id(1L)
                .username("user@example.com")
                .password("secret")
                .role(Role.USER)
                .build();

        testUserDTO = new UserDTO();
        testUserDTO.setEmail("user@example.com");
        testUserDTO.setRole(Role.ADMIN);
    }

    @Test
    void givenExistingUser_whenFindUserByEmail_thenReturnsUser() {
        // Given
        when(userRepository.findByUsername("user@example.com")).thenReturn(Optional.of(testUser));

        // When
        User result = userService.findUserByEmail("user@example.com");

        // Then
        assertNotNull(result);
        assertEquals("user@example.com", result.getUsername());
        verify(userRepository).findByUsername("user@example.com");
    }

    @Test
    void givenNonexistentEmail_whenFindUserByEmail_thenThrowsException() {
        // Given
        when(userRepository.findByUsername("missing@example.com")).thenReturn(Optional.empty());

        // When + Then
        assertThrows(UserNotFoundException.class, () -> userService.findUserByEmail("missing@example.com"));
        verify(userRepository).findByUsername("missing@example.com");
    }

    @Test
    void givenUsersInRepo_whenListAllUsers_thenReturnsList() {
        // Given
        List<User> users = List.of(testUser);
        when(userRepository.findAll()).thenReturn(users);

        // When
        List<User> result = userService.listAllUsers();

        // Then
        assertEquals(1, result.size());
        assertEquals("user@example.com", result.get(0).getUsername());
        verify(userRepository).findAll();
    }

    @Test
    void givenEmail_whenDeleteUser_thenRepositoryCalled() {
        // Given
        String email = "user@example.com";
        doNothing().when(userRepository).deleteByUsername(email);

        // When
        userService.deleteUser(email);

        // Then
        verify(userRepository).deleteByUsername(email);
    }

    @Test
    void givenValidDTO_whenUpdateUser_thenReturnsUpdatedUser() {
        // Given
        when(userRepository.findByUsername("user@example.com")).thenReturn(Optional.of(testUser));
        doNothing().when(userMapper).updateEntityFromDto(testUser, testUserDTO);
        when(userRepository.save(testUser)).thenReturn(testUser);

        // When
        User result = userService.updateUser(testUserDTO);

        // Then
        assertNotNull(result);
        verify(userRepository).findByUsername("user@example.com");
        verify(userMapper).updateEntityFromDto(testUser, testUserDTO);
        verify(userRepository).save(testUser);
    }

    @Test
    void givenInvalidDTOEmail_whenUpdateUser_thenThrowsException() {
        // Given
        testUserDTO.setEmail("invalid@example.com");
        when(userRepository.findByUsername("invalid@example.com")).thenReturn(Optional.empty());

        // When + Then
        assertThrows(UserNotFoundException.class, () -> userService.updateUser(testUserDTO));
        verify(userRepository).findByUsername("invalid@example.com");
        verify(userMapper, never()).updateEntityFromDto(any(), any());
        verify(userRepository, never()).save(any());
    }
}
