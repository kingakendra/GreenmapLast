package com.example.green_map.security.controller;

import com.example.green_map.mapper.UserMapper;
import com.example.green_map.security.DTO.UserDTO;
import com.example.green_map.security.entity.User;
import com.example.green_map.security.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "User Manager", description = "User listing, update, deletion by email")
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping("/{email}")
    @Operation(
            summary = "Get user by email",
            description = "Returns a user with the given email address.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "User found"),
                    @ApiResponse(responseCode = "404", description = "User not found")
            }
    )
    public UserDTO getUserByEmail(@PathVariable("email") String email) {
        User user = userService.findUserByEmail(email);
        return userMapper.toResponse(user);
    }

    @GetMapping
    @Operation(
            summary = "List all users",
            description = "Returns a list of all registered users.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Users listed successfully")
            }
    )
    public List<UserDTO> getAllUsers() {
        return userService.listAllUsers().stream()
                .map(userMapper::toResponse)
                .collect(Collectors.toList());
    }

    @DeleteMapping("/{email}")
    @Operation(
            summary = "Delete user by email",
            description = "Deletes a user with the specified email address.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "User deleted successfully"),
                    @ApiResponse(responseCode = "404", description = "User not found")
            }
    )
    public ResponseEntity<String> deleteUser(@PathVariable("email") String email) {
        userService.deleteUser(email);
        return ResponseEntity.ok("User with email '" + email + "' was deleted successfully.");
    }

    @PutMapping
    @Operation(
            summary = "Update user's role",
            description = "Updates the role of a user based on the given email.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "User updated successfully"),
                    @ApiResponse(responseCode = "400", description = "Invalid input"),
                    @ApiResponse(responseCode = "404", description = "User not found")
            }
    )
    public ResponseEntity<UserDTO> updateUser(@Valid @RequestBody UserDTO newUserDTO) {
        User updated = userService.updateUser(newUserDTO);
        return ResponseEntity.ok(userMapper.toResponse(updated));
    }


}
