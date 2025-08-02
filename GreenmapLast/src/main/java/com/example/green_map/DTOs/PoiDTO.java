package com.example.green_map.DTOs;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Schema(description = "DTO used when creating or updating a POI")
public class PoiDTO {

    @NotBlank
    @Schema(description = "Name of the POI", example = "City Park")
    private String name;

    @NotBlank
    @Schema(description = "Main category of the POI", example = "Park")
    private String category;

    @Schema(description = "Optional sub-category", example = "Botanical Garden")
    private String subCategory;

    @Schema(description = "Description of the POI", example = "A large urban park with gardens and lakes.")
    private String description;

    @Schema(description = "Website URL", example = "https://example.com")
    private String url;

    @Schema(description = "Contact email", example = "info@example.com")
    private String email;

    @Schema(description = "Phone number", example = "+36 30 123 4567")
    private String phoneNumber;

    @NotBlank
    @Schema(description = "Address of the POI", example = "1146 Budapest, Állatkerti körút 1.")
    private String address;

    @NotNull
    @Schema(description = "Longitude coordinate", example = "19.0836")
    private Double longitude;

    @NotNull
    @Schema(description = "Latitude coordinate", example = "47.5145")
    private Double latitude;

    @Schema(description = "Opening hours", example = "Mon–Sun: 08:00–18:00")
    private String openingHours;
}
