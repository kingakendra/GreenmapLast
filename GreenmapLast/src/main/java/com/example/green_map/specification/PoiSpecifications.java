package com.example.green_map.specification;

import com.example.green_map.DTOs.PoiFilterDTO;
import com.example.green_map.entity.PointOfInterest;
import org.springframework.data.jpa.domain.Specification;

public class PoiSpecifications {

    public static Specification<PointOfInterest> filter(PoiFilterDTO filter) {
        return (root, query, cb) -> {
            var predicates = cb.conjunction();

            if (filter.getName() != null) {
                predicates = cb.and(predicates,
                        cb.like(cb.lower(root.get("name")), "%" + filter.getName().toLowerCase() + "%"));
            }
            if (filter.getCategory() != null) {
                predicates = cb.and(predicates,
                        cb.equal(root.get("category"), filter.getCategory()));
            }
            if (filter.getSubCategory() != null) {
                predicates = cb.and(predicates,
                        cb.equal(root.get("subCategory"), filter.getSubCategory()));
            }
            if (filter.getDescription() != null) {
                predicates = cb.and(predicates,
                        cb.like(cb.lower(root.get("description")), "%" + filter.getDescription().toLowerCase() + "%"));
            }
            if (filter.getAddress() != null) {
                predicates = cb.and(predicates,
                        cb.like(cb.lower(root.get("address")), "%" + filter.getAddress().toLowerCase() + "%"));
            }
            if (filter.getUrl() != null) {
                predicates = cb.and(predicates,
                        cb.like(cb.lower(root.get("url")), "%" + filter.getUrl().toLowerCase() + "%"));
            }
            if (filter.getEmail() != null) {
                predicates = cb.and(predicates,
                        cb.like(cb.lower(root.get("email")), "%" + filter.getEmail().toLowerCase() + "%"));
            }
            if (filter.getPhoneNumber() != null) {
                predicates = cb.and(predicates,
                        cb.like(cb.lower(root.get("phoneNumber")), "%" + filter.getPhoneNumber().toLowerCase() + "%"));
            }
            if (filter.getLongitude() != null) {
                predicates = cb.and(predicates,
                        cb.equal(root.get("longitude"), filter.getLongitude()));
            }
            if (filter.getLatitude() != null) {
                predicates = cb.and(predicates,
                        cb.equal(root.get("latitude"), filter.getLatitude()));
            }
            if (filter.getOpeningHours() != null) {
                predicates = cb.and(predicates,
                        cb.like(cb.lower(root.get("openingHours")), "%" + filter.getOpeningHours().toLowerCase() + "%"));
            }

            return predicates;
        };
    }

}

