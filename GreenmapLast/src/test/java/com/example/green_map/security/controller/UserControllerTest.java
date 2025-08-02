package com.example.green_map.security.controller;

import com.example.green_map.mapper.UserMapper;
import com.example.green_map.security.DTO.UserDTO;
import com.example.green_map.security.entity.User;
import com.example.green_map.security.enums.Role;
import com.example.green_map.security.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.*;

@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    @Mock
    private UserService userService;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserController userController;

    private User testUser;
    private UserDTO testUserDTO;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setUsername("testuser@example.com");
        testUser.setRole(Role.USER);

        testUserDTO = new UserDTO();
        testUserDTO.setEmail("testuser@example.com");
        testUserDTO.setRole(Role.USER);
    }

    @Test
    void getUserByEmail_ShouldReturnUserDTO_WhenUserExists() {
        // Given
        given(userService.findUserByEmail("testuser@example.com")).willReturn(testUser);
        given(userMapper.toResponse(testUser)).willReturn(testUserDTO);

        // When
        UserDTO result = userController.getUserByEmail("testuser@example.com");

        // Then
        assertNotNull(result);
        assertEquals("testuser@example.com", result.getEmail());
        verify(userService).findUserByEmail("testuser@example.com");
        verify(userMapper).toResponse(testUser);
    }

    @Test
    void getAllUsers_ShouldReturnListOfUserDTOs() {
        // Given
        List<User> users = List.of(testUser);
        List<UserDTO> userDTOs = List.of(testUserDTO);

        given(userService.listAllUsers()).willReturn(users);
        given(userMapper.toResponse(testUser)).willReturn(testUserDTO);

        // When
        List<UserDTO> result = userController.getAllUsers();

        // Then
        assertEquals(1, result.size());
        assertEquals("testuser@example.com", result.get(0).getEmail());
        verify(userService).listAllUsers();
        verify(userMapper).toResponse(testUser);
    }

    @Test
    void deleteUser_ShouldReturnSuccessMessage() {
        // Given
        String email = "testuser@example.com";
        willDoNothing().given(userService).deleteUser(email);

        // When
        ResponseEntity<String> response = userController.deleteUser(email);

        // Then
        assertEquals(200, response.getStatusCodeValue());
        assertTrue(response.getBody().contains("was deleted successfully"));
        verify(userService).deleteUser(email);
    }

    @Test
    void updateUser_ShouldReturnUpdatedUserDTO() {
        // Given
        given(userService.updateUser(testUserDTO)).willReturn(testUser);
        given(userMapper.toResponse(testUser)).willReturn(testUserDTO);

        // When
        ResponseEntity<UserDTO> response = userController.updateUser(testUserDTO);

        // Then
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("testuser@example.com", response.getBody().getEmail());
        verify(userService).updateUser(testUserDTO);
        verify(userMapper).toResponse(testUser);
    }
}
