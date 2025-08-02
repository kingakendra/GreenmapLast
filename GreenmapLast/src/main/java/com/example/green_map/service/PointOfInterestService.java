package com.example.green_map.service;

import com.example.green_map.DTOs.PaginatedResponseDTO;
import com.example.green_map.DTOs.PoiDTO;
import com.example.green_map.DTOs.PoiFilterDTO;
import com.example.green_map.DTOs.PoiResponseDTO;
import com.example.green_map.entity.PointOfInterest;
import com.example.green_map.exceptions.DuplicatePoiException;
import com.example.green_map.exceptions.PoiNotFoundException;
import com.example.green_map.mapper.PointOfInterestMapper;
import com.example.green_map.repository.PointOfInterestRepository;
import com.example.green_map.specification.PoiSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;


@Service
public class PointOfInterestService {

    private final PointOfInterestRepository poiRepository;
    private final PointOfInterestMapper poiMapper;

    public PointOfInterestService(PointOfInterestRepository poiRepository,
                                  PointOfInterestMapper poiMapper) {
        this.poiRepository = poiRepository;
        this.poiMapper = poiMapper;
    }

    public PoiResponseDTO createPOI(PoiDTO request) {
        if (poiRepository.existsByNameAndAddress(request.getName(), request.getAddress())) {
            throw new DuplicatePoiException(
                    String.format("POI with name '%s' and address '%s' already exists.",
                            request.getName(), request.getAddress())
            );
        }
        if (poiRepository.existsByLatitudeAndLongitude(request.getLatitude(), request.getLongitude())) {
            throw new DuplicatePoiException(
                    String.format("POI with latitude '%s' and longitude '%s' already exists.",
                            request.getLatitude(), request.getLongitude())
            );
        }

        PointOfInterest entity = poiMapper.toEntity(request);
        entity = poiRepository.save(entity);
        return poiMapper.toResponse(entity);
    }


    public PoiResponseDTO updatePOI(Long id, PoiDTO request) {
        PointOfInterest poi = poiRepository.findById(id)
                .orElseThrow(() -> new PoiNotFoundException(id));

        if ((!Objects.equals(poi.getName(), request.getName()) || !Objects.equals(poi.getAddress(), request.getAddress()))
                && poiRepository.existsByNameAndAddressAndIdNot(request.getName(), request.getAddress(), id)) {
            throw new DuplicatePoiException(
                    String.format("POI with name '%s' and address '%s' already exists.", request.getName(), request.getAddress()));
        }


        if ((!Objects.equals(poi.getLatitude(), request.getLatitude()) ||
                !Objects.equals(poi.getLongitude(), request.getLongitude()))
                && poiRepository.existsByLatitudeAndLongitudeAndIdNot(request.getLatitude(), request.getLongitude(), id)) {
            throw new DuplicatePoiException(
                    String.format("POI with latitude '%s' and longitude '%s' already exists.",
                            request.getLatitude(), request.getLongitude()));
        }


        poiMapper.updateEntityFromRequest(poi, request);
        poi = poiRepository.save(poi);
        return poiMapper.toResponse(poi);
    }

    public void deletePOI(Long id) {
        if (!poiRepository.existsById(id)) {
            throw new PoiNotFoundException(id);
        }
        poiRepository.deleteById(id);
    }

    public PoiResponseDTO getPOI(Long id) {
        PointOfInterest poi = poiRepository.findById(id)
                .orElseThrow(() -> new PoiNotFoundException(id));
        return poiMapper.toResponse(poi);
    }

    public PaginatedResponseDTO<PoiResponseDTO> getAllPOIs(PoiFilterDTO filter, int page, int size, String sortBy, String sortDir) {
        Specification<PointOfInterest> spec = PoiSpecifications.filter(filter);

        Sort.Direction direction = sortDir.equalsIgnoreCase("DESC") ? Sort.Direction.DESC : Sort.Direction.ASC;
        var pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));

        Page<PointOfInterest> poiPage = poiRepository.findAll(spec, pageable);

        List<PoiResponseDTO> content = poiPage
                .getContent()
                .stream()
                .map(poiMapper::toResponse)
                .toList();

        return new PaginatedResponseDTO<>(
                content,
                poiPage.getNumber(),
                poiPage.getSize(),
                poiPage.getTotalElements(),
                poiPage.getTotalPages(),
                poiPage.isLast()
        );
    }

}

