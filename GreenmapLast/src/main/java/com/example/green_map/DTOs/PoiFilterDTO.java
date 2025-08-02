package com.example.green_map.DTOs;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "DTO used to filter POIs")
public class PoiFilterDTO {

    @Schema(description = "Filter by name")
    private String name;

    @Schema(description = "Filter by category")
    private String category;

    @Schema(description = "Filter by sub-category")
    private String subCategory;

    @Schema(description = "Filter by description content")
    private String description;

    @Schema(description = "Filter by website URL")
    private String url;

    @Schema(description = "Filter by email")
    private String email;

    @Schema(description = "Filter by phone number")
    private String phoneNumber;

    @Schema(description = "Filter by address")
    private String address;

    @Schema(description = "Filter by longitude")
    private Double longitude;

    @Schema(description = "Filter by latitude")
    private Double latitude;

    @Schema(description = "Filter by opening hours")
    private String openingHours;
}
