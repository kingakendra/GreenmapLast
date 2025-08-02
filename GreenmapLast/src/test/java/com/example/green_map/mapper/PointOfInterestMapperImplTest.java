package com.example.green_map.mapper;


import com.example.green_map.DTOs.PoiDTO;
import com.example.green_map.DTOs.PoiResponseDTO;
import com.example.green_map.entity.PointOfInterest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PointOfInterestMapperImplTest {

    private PointOfInterestMapperImpl mapper;

    @BeforeEach
    void setUp() {
        mapper = new PointOfInterestMapperImpl();
    }

    @Test
    void testToEntity_mapsAllFields() {
        // Given
        PoiDTO dto = new PoiDTO();
        dto.setName("Test Name");
        dto.setCategory("Test Category");
        dto.setSubCategory("Test Subcategory");
        dto.setDescription("Description");
        dto.setUrl("http://example.com");
        dto.setEmail("test@example.com");
        dto.setPhoneNumber("123456789");
        dto.setAddress("Test Address");
        dto.setLatitude(47.4979);
        dto.setLongitude(19.0402);
        dto.setOpeningHours("H-P 9-17");

        // When
        PointOfInterest entity = mapper.toEntity(dto);

        // Then
        assertNotNull(entity);
        assertEquals(dto.getName(), entity.getName());
        assertEquals(dto.getCategory(), entity.getCategory());
        assertEquals(dto.getSubCategory(), entity.getSubCategory());
        assertEquals(dto.getDescription(), entity.getDescription());
        assertEquals(dto.getUrl(), entity.getUrl());
        assertEquals(dto.getEmail(), entity.getEmail());
        assertEquals(dto.getPhoneNumber(), entity.getPhoneNumber());
        assertEquals(dto.getAddress(), entity.getAddress());
        assertEquals(dto.getLatitude(), entity.getLatitude());
        assertEquals(dto.getLongitude(), entity.getLongitude());
        assertEquals(dto.getOpeningHours(), entity.getOpeningHours());
    }

    @Test
    void testUpdateEntityFromRequest_overwritesAllFields() {
        // Given
        PoiDTO dto = new PoiDTO();
        dto.setName("Updated");
        dto.setCategory("UpdatedCat");
        dto.setLatitude(15.0);
        dto.setLongitude(70.0);

        PointOfInterest entity = new PointOfInterest();
        entity.setName("OldName");
        entity.setCategory("OldCat");
        entity.setLatitude(99.0);
        entity.setLongitude(88.0);

        // When
        mapper.updateEntityFromRequest(entity, dto);

        // Then
        assertEquals(dto.getName(), entity.getName());
        assertEquals(dto.getCategory(), entity.getCategory());
        assertEquals(dto.getLatitude(), entity.getLatitude());
        assertEquals(dto.getLongitude(), entity.getLongitude());
    }

    @Test
    void testToResponse_mapsAllFields() {
        // Given
        PointOfInterest entity = new PointOfInterest();
        entity.setId(1L);
        entity.setName("Test");
        entity.setCategory("Category");
        entity.setLatitude(10.0);
        entity.setLongitude(20.0);

        // When
        PoiResponseDTO dto = mapper.toResponse(entity);

        // Then
        assertNotNull(dto);
        assertEquals(entity.getId(), dto.getId());
        assertEquals(entity.getName(), dto.getName());
        assertEquals(entity.getCategory(), dto.getCategory());
        assertEquals(entity.getLatitude(), dto.getLatitude());
        assertEquals(entity.getLongitude(), dto.getLongitude());
    }

}

