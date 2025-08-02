package com.example.green_map.security.service;

import com.example.green_map.security.DTO.LoginRequest;
import com.example.green_map.security.exceptions.InvalidCredentialsException;
import com.example.green_map.security.exceptions.UserAlreadyExistsException;
import com.example.green_map.security.exceptions.UserNotFoundException;
import com.example.green_map.security.DTO.RegisterRequest;
import com.example.green_map.security.entity.User;
import com.example.green_map.security.enums.Role;
import com.example.green_map.security.record.LoginResponse;
import com.example.green_map.security.record.RegisterResponse;
import com.example.green_map.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public RegisterResponse register(RegisterRequest request) {

        String usernameToUse = request.getUsername();
        if (usernameToUse == null || usernameToUse.isBlank()) {
            usernameToUse = request.getEmail();
        }

        if (usernameToUse == null || usernameToUse.isBlank()) {
            throw new InvalidCredentialsException("Username or email must be provided");
        }

        if (userRepository.existsByUsername(usernameToUse)) {
            throw new UserAlreadyExistsException(usernameToUse);
        }

        User user = User.builder()
                .username(usernameToUse)
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .build();

        userRepository.save(user);
        return new RegisterResponse( user.getUsername(), user.getRole().name());
    }


    public LoginResponse authenticate(LoginRequest request) {

        final String loginFinal;

        if (request.getUsername() != null && !request.getUsername().isBlank()) {
            loginFinal = request.getUsername();
        } else if (request.getEmail() != null && !request.getEmail().isBlank()) {
            loginFinal = request.getEmail();
        } else {
            throw new InvalidCredentialsException("Username or email must be provided");
        }

        User user = userRepository.findByUsername(loginFinal)
                .orElseThrow(() -> new UserNotFoundException(loginFinal));

        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), request.getPassword()));
        } catch (Exception e) {
            throw new InvalidCredentialsException();
        }

        String token = jwtService.generateToken(
                new org.springframework.security.core.userdetails.User(
                        user.getUsername(),
                        user.getPassword(),
                        java.util.Collections.singletonList(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
                )
        );

        return new LoginResponse(user.getUsername(), user.getRole().name(), token);
    }


    public void updateUserRole(Long userId, Role newRole) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));

        user.setRole(newRole);
        userRepository.save(user);
    }


}

