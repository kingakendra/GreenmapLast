package com.example.green_map.security.controller;


import com.example.green_map.security.enums.Role;
import com.example.green_map.security.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/admin")
@SecurityRequirement(name = "bearerAuth")
@RequiredArgsConstructor
@Tag(name = "Admin operations", description = "Endpoints for admin-level user management")

public class AdminController {

    private final AuthService authService;

    @PutMapping("/users/{id}/role")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(
            summary = "Update user role",
            description = "Allows an admin to update the role of a user by user ID.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "User role updated successfully"),
                    @ApiResponse(responseCode = "400", description = "Invalid role value or bad request"),
                    @ApiResponse(responseCode = "403", description = "Forbidden - user is not admin"),
                    @ApiResponse(responseCode = "404", description = "User not found"),
                    @ApiResponse(responseCode = "500", description = "Unexpected server error")
            }
    )
    public ResponseEntity<String> updateUserRole(
            @PathVariable Long id,
            @RequestParam Role role
    ) {
        authService.updateUserRole(id, role);
        return ResponseEntity.ok("User role updated to: " + role.name());
    }
}
