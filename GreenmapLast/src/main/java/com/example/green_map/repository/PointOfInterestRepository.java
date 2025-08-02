package com.example.green_map.repository;

import com.example.green_map.entity.PointOfInterest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface PointOfInterestRepository
        extends JpaRepository<PointOfInterest, Long>,
        JpaSpecificationExecutor<PointOfInterest> {
    boolean existsByNameAndAddress(String name, String address);

    boolean existsByLatitudeAndLongitude(Double latitude, Double longitude);

    boolean existsByNameAndAddressAndIdNot(String name, String address, Long id);

    boolean existsByLatitudeAndLongitudeAndIdNot(Double latitude, Double longitude, Long id);


}

