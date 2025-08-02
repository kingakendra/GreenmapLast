package com.example.green_map.DTOs;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "DTO used when returning POI data to clients")
public class PoiResponseDTO {

    @Schema(description = "Unique identifier of the POI", example = "42")
    private Long id;

    @Schema(description = "Name of the POI")
    private String name;

    @Schema(description = "Main category of the POI")
    private String category;

    @Schema(description = "Optional sub-category")
    private String subCategory;

    @Schema(description = "Description of the POI")
    private String description;

    @Schema(description = "Website URL")
    private String url;

    @Schema(description = "Contact email")
    private String email;

    @Schema(description = "Phone number")
    private String phoneNumber;

    @Schema(description = "Address of the POI")
    private String address;

    @Schema(description = "Longitude coordinate")
    private Double longitude;

    @Schema(description = "Latitude coordinate")
    private Double latitude;

    @Schema(description = "Opening hours")
    private String openingHours;
}
