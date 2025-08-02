package com.example.green_map.security.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Login request containing credentials for authentication")
public class LoginRequest {

    @Schema(
            description = "Username used for login (can be same as email)",
            example = "testuser"
    )
    private String username;

    @Schema(
            description = "Email address of the user",
            example = "testuser@example.com"
    )
    private String email;

    @Schema(
            description = "User's password in plain text",
            example = "P@ssw0rd123"
    )
    private String password;
}
