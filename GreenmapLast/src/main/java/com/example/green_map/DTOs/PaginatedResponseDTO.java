package com.example.green_map.DTOs;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
@Schema(description = "Generic paginated response structure")
public class PaginatedResponseDTO<T> {

    @Schema(description = "List of content items on the current page")
    private List<T> content;

    @Schema(description = "Current page number (zero-based)")
    private int pageNumber;

    @Schema(description = "Number of elements per page")
    private int pageSize;

    @Schema(description = "Total number of elements across all pages")
    private long totalElements;

    @Schema(description = "Total number of pages")
    private int totalPages;

    @Schema(description = "Is this the last page?")
    private boolean last;
}

