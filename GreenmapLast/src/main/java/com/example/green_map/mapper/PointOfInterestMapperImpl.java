package com.example.green_map.mapper;

import com.example.green_map.DTOs.PoiDTO;
import com.example.green_map.DTOs.PoiResponseDTO;
import com.example.green_map.entity.PointOfInterest;
import org.springframework.stereotype.Component;

@Component
public class PointOfInterestMapperImpl implements PointOfInterestMapper {

    @Override
    public PointOfInterest toEntity(PoiDTO dto) {
        if (dto == null) {
            return null;
        }

        PointOfInterest poi = new PointOfInterest();
        poi.setName(dto.getName());
        poi.setCategory(dto.getCategory());
        poi.setSubCategory(dto.getSubCategory());
        poi.setDescription(dto.getDescription());
        poi.setUrl(dto.getUrl());
        poi.setEmail(dto.getEmail());
        poi.setPhoneNumber(dto.getPhoneNumber());
        poi.setAddress(dto.getAddress());
        poi.setLongitude(dto.getLongitude());
        poi.setLatitude(dto.getLatitude());
        poi.setOpeningHours(dto.getOpeningHours());

        return poi;
    }

    @Override
    public void updateEntityFromRequest(PointOfInterest entity, PoiDTO dto) {
        if (dto == null || entity == null) {
            return;
        }

        entity.setName(dto.getName());
        entity.setCategory(dto.getCategory());
        entity.setSubCategory(dto.getSubCategory());
        entity.setDescription(dto.getDescription());
        entity.setUrl(dto.getUrl());
        entity.setEmail(dto.getEmail());
        entity.setPhoneNumber(dto.getPhoneNumber());
        entity.setAddress(dto.getAddress());
        entity.setLongitude(dto.getLongitude());
        entity.setLatitude(dto.getLatitude());
        entity.setOpeningHours(dto.getOpeningHours());
    }

    @Override
    public PoiResponseDTO toResponse(PointOfInterest entity) {
        if (entity == null) {
            return null;
        }

        PoiResponseDTO dto = new PoiResponseDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setCategory(entity.getCategory());
        dto.setSubCategory(entity.getSubCategory());
        dto.setDescription(entity.getDescription());
        dto.setUrl(entity.getUrl());
        dto.setEmail(entity.getEmail());
        dto.setPhoneNumber(entity.getPhoneNumber());
        dto.setAddress(entity.getAddress());
        dto.setLongitude(entity.getLongitude());
        dto.setLatitude(entity.getLatitude());
        dto.setOpeningHours(entity.getOpeningHours());

        return dto;
    }
}
