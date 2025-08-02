package com.example.green_map.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pois")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder
public class PointOfInterest {
    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String category;


    private String subCategory;

    private String description;

    private String url;

    private String email;


    private String phoneNumber;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private Double longitude;

    @Column(nullable = false)
    private Double latitude;


    private String openingHours;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


}

