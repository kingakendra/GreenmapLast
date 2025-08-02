package com.example.green_map.controller;

import com.example.green_map.DTOs.PaginatedResponseDTO;
import com.example.green_map.DTOs.PoiDTO;
import com.example.green_map.DTOs.PoiFilterDTO;
import com.example.green_map.DTOs.PoiResponseDTO;
import com.example.green_map.service.PointOfInterestService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class PointOfInterestControllerTest {

    @Mock
    private PointOfInterestService poiService;

    @InjectMocks
    private PointOfInterestController underTest;


    @Test
    public void testCreatePOI() {
        // Given
        var request = new PoiDTO();
        var response = new PoiResponseDTO();
        given(poiService.createPOI(request)).willReturn(response);

        // When
        var result = underTest.createPOI(request);

        // Then
        assertNotNull(result);
        verify(poiService).createPOI(request);
    }

    @Test
    public void testFilterPOIs() {
        // Given
        PoiFilterDTO filter = new PoiFilterDTO();
        int page = 0;
        int size = 10;
        String sortBy = "id";
        String sortDir = "ASC";

        PoiResponseDTO poiResponse = new PoiResponseDTO();
        PaginatedResponseDTO<PoiResponseDTO> paginatedResponse =
                new PaginatedResponseDTO<>(
                        List.of(poiResponse),
                        page,
                        size,
                        1L,
                        1,
                        true
                );


        given(poiService.getAllPOIs(filter, page, size, sortBy, sortDir))
                .willReturn(paginatedResponse);

        // When
        PaginatedResponseDTO<PoiResponseDTO> result =
                underTest.filterPOIs(filter, page, size, sortBy, sortDir);

        // Then
        assertNotNull(result);
        assertEquals(1, result.getContent().size());
        assertEquals(page, result.getPageNumber());
        assertEquals(size, result.getPageSize());
        assertEquals(1L, result.getTotalElements());
        assertTrue(result.isLast());

        verify(poiService).getAllPOIs(filter, page, size, sortBy, sortDir);
    }


    @Test
    public void testUpdatePOI() {
        // Given
        Long id = 1L;
        var request = new PoiDTO();
        var response = new PoiResponseDTO();
        given(poiService.updatePOI(id, request)).willReturn(response);

        // When
        var result = underTest.updatePOI(id, request);

        // Then
        assertNotNull(result);
        verify(poiService).updatePOI(id, request);
    }

    @Test
    public void testDeletePOI() {
        // Given
        Long id = 2L;

        // When
        underTest.deletePOI(id);

        // Then
        verify(poiService).deletePOI(id);
    }

    @Test
    public void testGetPOI() {
        // Given
        Long id = 3L;
        var response = new PoiResponseDTO();
        given(poiService.getPOI(id)).willReturn(response);

        // When
        var result = underTest.getPOI(id);

        // Then
        assertNotNull(result);
        verify(poiService).getPOI(id);
    }

    @Test
    public void testGetAllPOIs() {
        // Given
        PoiFilterDTO filter = new PoiFilterDTO();
        int page = 0;
        int size = 10;
        String sortBy = "id";
        String sortDir = "ASC";

        PoiResponseDTO poiResponse = new PoiResponseDTO();
        PaginatedResponseDTO<PoiResponseDTO> paginatedResponse =
                new PaginatedResponseDTO<>(
                        List.of(poiResponse),
                        page,
                        size,
                        1L,
                        1,
                        true
                );

        given(poiService.getAllPOIs(filter, page, size, sortBy, sortDir))
                .willReturn(paginatedResponse);

        // When
        PaginatedResponseDTO<PoiResponseDTO> result =
                underTest.getAllPOIs(filter, page, size, sortBy, sortDir);

        // Then
        assertNotNull(result);
        assertEquals(1, result.getContent().size());
        assertEquals(page, result.getPageNumber());
        assertEquals(size, result.getPageSize());
        assertEquals(1L, result.getTotalElements());
        assertTrue(result.isLast());

        verify(poiService).getAllPOIs(filter, page, size, sortBy, sortDir);
    }

}
