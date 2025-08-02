package com.example.green_map.security.service;

import com.example.green_map.security.DTO.LoginRequest;
import com.example.green_map.security.DTO.RegisterRequest;
import com.example.green_map.security.entity.User;
import com.example.green_map.security.enums.Role;
import com.example.green_map.security.exceptions.InvalidCredentialsException;
import com.example.green_map.security.exceptions.UserAlreadyExistsException;
import com.example.green_map.security.exceptions.UserNotFoundException;
import com.example.green_map.security.record.LoginResponse;
import com.example.green_map.security.record.RegisterResponse;
import com.example.green_map.security.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;


    @Test
    void givenNewUserWithUsername_whenRegister_thenUserIsSaved() {
        // Given
        RegisterRequest request = new RegisterRequest();
        request.setUsername("testuser");
        request.setPassword("password");

        when(userRepository.existsByUsername("testuser")).thenReturn(false);
        when(passwordEncoder.encode("password")).thenReturn("encodedPassword");

        // When
        RegisterResponse response = authService.register(request);

        // Then
        verify(userRepository).save(argThat(user ->
                "testuser".equals(user.getUsername()) &&
                        "encodedPassword".equals(user.getPassword()) &&
                        Role.USER.equals(user.getRole())
        ));

        assertEquals("testuser", response.username());
        assertEquals("USER", response.role());
    }

    @Test
    void givenNewUserWithEmailOnly_whenRegister_thenUsernameIsEmailAndUserIsSaved() {
        // Given
        RegisterRequest request = new RegisterRequest();
        request.setUsername(null);
        request.setEmail("email@example.com");
        request.setPassword("password");

        when(userRepository.existsByUsername("email@example.com")).thenReturn(false);
        when(passwordEncoder.encode("password")).thenReturn("encodedPassword");

        // When
        RegisterResponse response = authService.register(request);

        // Then
        verify(userRepository).save(argThat(user ->
                "email@example.com".equals(user.getUsername()) &&
                        "encodedPassword".equals(user.getPassword()) &&
                        Role.USER.equals(user.getRole())
        ));

        assertEquals("email@example.com", response.username());
        assertEquals("USER", response.role());
    }

    @Test
    void givenNoUsernameNoEmail_whenRegister_thenThrowsInvalidCredentialsException() {
        // Given
        RegisterRequest request = new RegisterRequest();
        request.setUsername(null);
        request.setEmail(null);
        request.setPassword("password");

        // When + Then
        InvalidCredentialsException exception = assertThrows(InvalidCredentialsException.class, () -> {
            authService.register(request);
        });

        assertEquals("Username or email must be provided", exception.getMessage());
        verify(userRepository, never()).save(any());
    }

    @Test
    void givenExistingUsername_whenRegister_thenThrowsUserAlreadyExistsException() {
        // Given
        RegisterRequest request = new RegisterRequest();
        request.setUsername("existingUser");
        request.setEmail(null);
        request.setPassword("password");

        when(userRepository.existsByUsername("existingUser")).thenReturn(true);

        // When + Then
        assertThrows(UserAlreadyExistsException.class, () -> authService.register(request));
        verify(userRepository, never()).save(any());
    }

    @Test
    void givenExistingEmail_whenRegister_thenThrowsUserAlreadyExistsException() {
        // Given
        RegisterRequest request = new RegisterRequest();
        request.setUsername(null);
        request.setEmail("existingEmail@example.com");
        request.setPassword("password");

        when(userRepository.existsByUsername("existingEmail@example.com")).thenReturn(true);

        // When + Then
        assertThrows(UserAlreadyExistsException.class, () -> authService.register(request));
        verify(userRepository, never()).save(any());
    }

    @Test
    void givenValidUsername_whenAuthenticate_thenReturnsLoginResponse() {
        // Given
        String username = "testuser";
        String rawPassword = "password";
        String encodedPassword = "encodedPassword";

        User user = User.builder()
                .username(username)
                .password(encodedPassword)
                .role(Role.USER)
                .build();

        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setUsername(username);
        loginRequest.setPassword(rawPassword);

        when(userRepository.findByUsername(username)).thenReturn(Optional.of(user));
        when(jwtService.generateToken(any())).thenReturn("jwt-token");

        // When
        LoginResponse response = authService.authenticate(loginRequest);

        // Then
        assertEquals(username, response.username());
        assertEquals("USER", response.role());
        assertEquals("jwt-token", response.token());
        verify(authenticationManager).authenticate(any());
    }

    @Test
    void givenValidEmail_whenAuthenticate_thenReturnsLoginResponse() {
        // Given
        String email = "email@example.com";
        String rawPassword = "password";
        String encodedPassword = "encodedPassword";

        User user = User.builder()
                .username(email)
                .password(encodedPassword)
                .role(Role.USER)
                .build();

        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setUsername(null);
        loginRequest.setEmail(email);
        loginRequest.setPassword(rawPassword);

        when(userRepository.findByUsername(email)).thenReturn(Optional.of(user));
        when(jwtService.generateToken(any())).thenReturn("jwt-token");

        // When
        LoginResponse response = authService.authenticate(loginRequest);

        // Then
        assertEquals(email, response.username());
        assertEquals("USER", response.role());
        assertEquals("jwt-token", response.token());
        verify(authenticationManager).authenticate(any());
    }

    @Test
    void givenInvalidUsername_whenAuthenticate_thenThrowsUserNotFoundException() {
        // Given
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setUsername("wronguser");
        loginRequest.setPassword("password");

        when(userRepository.findByUsername("wronguser")).thenReturn(Optional.empty());

        // When + Then
        assertThrows(UserNotFoundException.class, () -> {
            authService.authenticate(loginRequest);
        });
    }

    @Test
    void givenValidUserId_whenUpdateUserRole_thenRoleIsUpdated() {
        // Given
        Long userId = 1L;
        User existingUser = User.builder()
                .id(userId)
                .username("testuser")
                .password("password")
                .role(Role.USER)
                .build();

        when(userRepository.findById(userId)).thenReturn(Optional.of(existingUser));

        // When
        authService.updateUserRole(userId, Role.ADMIN);

        // Then
        assertEquals(Role.ADMIN, existingUser.getRole());
        verify(userRepository).save(existingUser);
    }

    @Test
    void givenInvalidUserId_whenUpdateUserRole_thenThrowsUserNotFoundException() {
        // Given
        Long userId = 999L;
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        // When + Then
        assertThrows(UserNotFoundException.class, () -> {
            authService.updateUserRole(userId, Role.ADMIN);
        });

        verify(userRepository, never()).save(any());
    }
}
