package com.example.green_map.controller;

import com.example.green_map.DTOs.PaginatedResponseDTO;
import com.example.green_map.DTOs.PoiDTO;
import com.example.green_map.DTOs.PoiFilterDTO;
import com.example.green_map.DTOs.PoiResponseDTO;
import com.example.green_map.service.PointOfInterestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/poi")
@SecurityRequirement(name = "bearerAuth")
@Validated
@Tag(name = "Points of Interest", description = "CRUD operations and filtering for POIs")
public class PointOfInterestController {

    private final PointOfInterestService poiService;

    public PointOfInterestController(PointOfInterestService poiService) {
        this.poiService = poiService;
    }

    @PostMapping
    @Operation(
            summary = "Create new POI",
            description = "Creates a new point of interest with the given attributes.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "POI created successfully"),
                    @ApiResponse(responseCode = "400", description = "Validation failed or POI already exists"),
                    @ApiResponse(responseCode = "500", description = "Unexpected server error")
            }
    )
    public PoiResponseDTO createPOI(@RequestBody @Valid PoiDTO request) {
        return poiService.createPOI(request);
    }

    @PostMapping("/filter")
    @Operation(
            summary = "Filter POIs (POST)",
            description = "Returns POIs matching filter criteria in request body (use when filtering is complex).",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Filtered POIs returned"),
                    @ApiResponse(responseCode = "400", description = "Invalid filter parameters"),
                    @ApiResponse(responseCode = "500", description = "Unexpected server error")
            }
    )
    public PaginatedResponseDTO<PoiResponseDTO> filterPOIs(
            @RequestBody PoiFilterDTO filter,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDir
    ) {
        return poiService.getAllPOIs(filter, page, size, sortBy, sortDir);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update POI",
            description = "Updates an existing POI by its ID.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "POI updated successfully"),
                    @ApiResponse(responseCode = "400", description = "Validation failed or bad request"),
                    @ApiResponse(responseCode = "404", description = "POI not found"),
                    @ApiResponse(responseCode = "500", description = "Unexpected server error")
            }
    )
    public PoiResponseDTO updatePOI(@PathVariable @Min(1) Long id,
                                    @RequestBody @Valid PoiDTO request) {
        return poiService.updatePOI(id, request);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete POI",
            description = "Deletes the POI with the specified ID.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "POI deleted successfully"),
                    @ApiResponse(responseCode = "404", description = "POI not found"),
                    @ApiResponse(responseCode = "500", description = "Unexpected server error")
            }
    )
    public ResponseEntity<String> deletePOI(@PathVariable @Min(1) Long id) {
        poiService.deletePOI(id);
        return ResponseEntity.ok("POI deleted successfully.");
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get POI by ID",
            description = "Fetches details of a single POI.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "POI found"),
                    @ApiResponse(responseCode = "404", description = "POI not found"),
                    @ApiResponse(responseCode = "500", description = "Unexpected server error")
            }
    )
    public PoiResponseDTO getPOI(@PathVariable @Min(1) Long id) {
        return poiService.getPOI(id);
    }

    @GetMapping
    @Operation(
            summary = "Get all POIs (paginated)",
            description = "Returns paginated list of POIs with optional filters.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "POIs fetched successfully"),
                    @ApiResponse(responseCode = "400", description = "Invalid pagination or filter params"),
                    @ApiResponse(responseCode = "500", description = "Unexpected server error")
            }
    )
    public PaginatedResponseDTO<PoiResponseDTO> getAllPOIs(
            @ModelAttribute PoiFilterDTO filter,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDir
    ) {
        return poiService.getAllPOIs(filter, page, size, sortBy, sortDir);
    }


}

