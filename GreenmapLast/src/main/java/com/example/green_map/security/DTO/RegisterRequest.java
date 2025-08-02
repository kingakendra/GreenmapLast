package com.example.green_map.security.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "DTO used for user registration")
public class RegisterRequest {

    @Schema(
            description = "Username chosen by the user",
            example = "newuser123"
    )
    private String username;

    @Schema(
            description = "Email address of the user",
            example = "newuser@example.com"
    )
    private String email;

    @Schema(
            description = "Password chosen by the user (should be strong and secure)",
            example = "StrongP@ssw0rd!"
    )
    private String password;
}
