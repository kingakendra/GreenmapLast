package com.example.green_map.service;

import com.example.green_map.DTOs.PoiDTO;
import com.example.green_map.DTOs.PoiFilterDTO;
import com.example.green_map.DTOs.PoiResponseDTO;
import com.example.green_map.entity.PointOfInterest;
import com.example.green_map.exceptions.DuplicatePoiException;
import com.example.green_map.exceptions.PoiNotFoundException;
import com.example.green_map.mapper.PointOfInterestMapper;
import com.example.green_map.repository.PointOfInterestRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PointOfInterestServiceTest {

    @Mock
    private PointOfInterestRepository poiRepository;

    @Mock
    private PointOfInterestMapper poiMapper;

    @InjectMocks
    private PointOfInterestService underTest;


    @Test
    public void testCreatePOI() {
        // Given
        var dto = new PoiDTO();
        var entity = new PointOfInterest();
        var response = new PoiResponseDTO();

        given(poiMapper.toEntity(dto)).willReturn(entity);
        given(poiRepository.save(entity)).willReturn(entity);
        given(poiMapper.toResponse(entity)).willReturn(response);

        // When
        var result = underTest.createPOI(dto);

        // Then
        assertNotNull(result);
        verify(poiMapper).toEntity(dto);
        verify(poiRepository).save(entity);
        verify(poiMapper).toResponse(entity);
    }

    @Test
    public void testCreatePOI_whenNameAndAddressExists_shouldThrowException() {
        // Given
        PoiDTO dto = new PoiDTO();
        dto.setName("TestName");
        dto.setAddress("TestAddress");
        given(poiRepository.existsByNameAndAddress(dto.getName(), dto.getAddress())).willReturn(true);

        // When + Then
        assertThrows(DuplicatePoiException.class, () -> underTest.createPOI(dto));

        // Verify
        verify(poiRepository).existsByNameAndAddress(dto.getName(), dto.getAddress());
        verifyNoMoreInteractions(poiRepository);
    }

    @Test
    public void testCreatePOI_whenLatitudeAndLongitudeExists_shouldThrowException() {
        // Given
        PoiDTO dto = new PoiDTO();
        dto.setLatitude(15.0);
        dto.setLongitude(20.0);
        given(poiRepository.existsByNameAndAddress(dto.getName(), dto.getAddress())).willReturn(false);
        given(poiRepository.existsByLatitudeAndLongitude(dto.getLatitude(), dto.getLongitude())).willReturn(true);

        // When + Then
        assertThrows(DuplicatePoiException.class, () -> underTest.createPOI(dto));

        // Verify
        verify(poiRepository).existsByNameAndAddress(dto.getName(), dto.getAddress());
        verify(poiRepository).existsByLatitudeAndLongitude(dto.getLatitude(), dto.getLongitude());
        verifyNoMoreInteractions(poiRepository);
    }


    @Test
    public void testUpdatePOI() {
        // Given
        Long id = 1L;
        var dto = new PoiDTO();
        var entity = new PointOfInterest();
        var response = new PoiResponseDTO();

        given(poiRepository.findById(id)).willReturn(Optional.of(entity));
        given(poiRepository.save(entity)).willReturn(entity);
        given(poiMapper.toResponse(entity)).willReturn(response);

        // When
        var result = underTest.updatePOI(id, dto);

        // Then
        assertNotNull(result);
        verify(poiRepository).findById(id);
        verify(poiMapper).updateEntityFromRequest(entity, dto);
        verify(poiRepository).save(entity);
        verify(poiMapper).toResponse(entity);
    }

    @Test
    public void testUpdatePOI_whenNameAndAddressExists_shouldThrowException() {
        // Given
        Long id = 1L;
        PoiDTO dto = new PoiDTO();
        dto.setName("NewName");
        dto.setAddress("NewAddress");

        PointOfInterest entity = new PointOfInterest();
        entity.setName("OldName");
        entity.setAddress("OldAddress");

        given(poiRepository.findById(id)).willReturn(Optional.of(entity));
        given(poiRepository.existsByNameAndAddressAndIdNot(dto.getName(), dto.getAddress(), id)).willReturn(true);

        // When + Then
        assertThrows(DuplicatePoiException.class, () -> underTest.updatePOI(id, dto));

        // Verify
        verify(poiRepository).findById(id);
        verify(poiRepository).existsByNameAndAddressAndIdNot(dto.getName(), dto.getAddress(), id);
        verifyNoMoreInteractions(poiRepository);
    }

    @Test
    public void testUpdatePOI_whenLatitudeAndLongitudeExists_shouldThrowException() {
        // Given
        Long id = 1L;
        PoiDTO dto = new PoiDTO();
        dto.setLatitude(15.0);
        dto.setLongitude(20.0);
        dto.setName("NewName");
        dto.setAddress("NewAddress");

        PointOfInterest entity = new PointOfInterest();
        entity.setLatitude(30.0);
        entity.setLongitude(40.0);
        entity.setName("OldName");
        entity.setAddress("OldAddress");

        given(poiRepository.findById(id)).willReturn(Optional.of(entity));
        given(poiRepository.existsByNameAndAddressAndIdNot(dto.getName(), dto.getAddress(), id)).willReturn(false);
        given(poiRepository.existsByLatitudeAndLongitudeAndIdNot(dto.getLatitude(), dto.getLongitude(), id)).willReturn(true);

        // When + Then
        assertThrows(DuplicatePoiException.class, () -> underTest.updatePOI(id, dto));

        // Verify
        verify(poiRepository).findById(id);
        verify(poiRepository).existsByNameAndAddressAndIdNot(dto.getName(), dto.getAddress(), id);
        verify(poiRepository).existsByLatitudeAndLongitudeAndIdNot(dto.getLatitude(), dto.getLongitude(), id);
        verifyNoMoreInteractions(poiRepository);
    }


    @Test
    public void testDeletePOI_whenExists() {
        // Given
        Long id = 2L;
        given(poiRepository.existsById(id)).willReturn(true);

        // When
        underTest.deletePOI(id);

        // Then
        verify(poiRepository).deleteById(id);
    }

    @Test
    public void testDeletePOI_whenNotExists_shouldThrowException() {
        // Given
        Long id = 3L;
        given(poiRepository.existsById(id)).willReturn(false);

        // When + Then
        assertThrows(PoiNotFoundException.class, () -> underTest.deletePOI(id));
    }

    @Test
    public void testGetPOI() {
        // Given
        Long id = 4L;
        var entity = new PointOfInterest();
        var response = new PoiResponseDTO();

        given(poiRepository.findById(id)).willReturn(Optional.of(entity));
        given(poiMapper.toResponse(entity)).willReturn(response);

        // When
        var result = underTest.getPOI(id);

        // Then
        assertNotNull(result);
        verify(poiRepository).findById(id);
        verify(poiMapper).toResponse(entity);
    }

    @Test
    public void testGetPOI_whenNotFound_shouldThrowException() {
        // Given
        Long id = 5L;
        given(poiRepository.findById(id)).willReturn(Optional.empty());

        // When + Then
        assertThrows(PoiNotFoundException.class, () -> underTest.getPOI(id));
    }

    @Test
    public void testGetAllPOIs_withPaging() {
        // Given
        PoiFilterDTO filter = new PoiFilterDTO();
        int page = 0;
        int size = 10;
        String sortBy = "id";
        String sortDir = "ASC";

        PointOfInterest entity = new PointOfInterest();
        PoiResponseDTO responseDTO = new PoiResponseDTO();

        Page<PointOfInterest> poiPage = new PageImpl<>(
                List.of(entity),
                PageRequest.of(page, size),
                1
        );


        given(poiRepository.findAll(any(Specification.class), any(Pageable.class)))
                .willReturn(poiPage);

        given(poiMapper.toResponse(entity)).willReturn(responseDTO);

        // When
        var result = underTest.getAllPOIs(filter, page, size, sortBy, sortDir);

        // Then
        assertNotNull(result);
        assertEquals(1, result.getContent().size());
        assertEquals(page, result.getPageNumber());
        assertEquals(size, result.getPageSize());
        assertEquals(1, result.getTotalElements());
        assertEquals(1, result.getTotalPages());
        assertTrue(result.isLast());

        verify(poiRepository).findAll(any(Specification.class), any(Pageable.class));
        verify(poiMapper).toResponse(entity);
    }
}
