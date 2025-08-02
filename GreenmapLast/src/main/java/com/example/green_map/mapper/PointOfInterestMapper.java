package com.example.green_map.mapper;

import com.example.green_map.DTOs.PoiDTO;
import com.example.green_map.DTOs.PoiResponseDTO;
import com.example.green_map.entity.PointOfInterest;

public interface PointOfInterestMapper {

    PointOfInterest toEntity(PoiDTO dto);

    void updateEntityFromRequest(PointOfInterest entity, PoiDTO dto);

    PoiResponseDTO toResponse(PointOfInterest entity);
}
