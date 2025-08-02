package com.example.green_map.security.DTO;

import com.example.green_map.security.enums.Role;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO representing a user with email and role information")
public class UserDTO {

    @Schema(
            description = "User's email address, used as a unique identifier",
            example = "user@example.com"
    )
    private String email;

    @Schema(
            description = "Role assigned to the user (e.g., USER, ADMIN)",
            example = "USER"
    )
    private Role role;
}
