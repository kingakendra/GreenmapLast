package com.example.green_map.specification;


import com.example.green_map.DTOs.PoiFilterDTO;
import com.example.green_map.entity.PointOfInterest;
import org.junit.jupiter.api.Test;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PoiSpecificationsTest {

    @Test
    public void testFilter_withNullFields_shouldReturnNonNullSpecification() {
        // Given
        PoiFilterDTO filter = new PoiFilterDTO();

        // When
        Specification<PointOfInterest> spec = PoiSpecifications.filter(filter);

        // Then
        assertNotNull(spec);


        CriteriaBuilder cb = mock(CriteriaBuilder.class);
        CriteriaQuery<PointOfInterest> query = mock(CriteriaQuery.class);
        Root<PointOfInterest> root = mock(Root.class);


        when(cb.conjunction()).thenReturn(mock(jakarta.persistence.criteria.Predicate.class));
        when(cb.and(any(), any())).thenReturn(mock(jakarta.persistence.criteria.Predicate.class));
        when(cb.like(any(), anyString())).thenReturn(mock(jakarta.persistence.criteria.Predicate.class));
        when(cb.equal(any(), any())).thenReturn(mock(jakarta.persistence.criteria.Predicate.class));
        when(root.get(anyString())).thenReturn(mock(jakarta.persistence.criteria.Path.class));


        assertDoesNotThrow(() -> {
            var predicate = spec.toPredicate(root, query, cb);
            assertNotNull(predicate);
        });
    }

    @Test
    public void testFilter_withSomeFieldsSet_shouldReturnNonNullSpecification() {
        // Given
        PoiFilterDTO filter = new PoiFilterDTO();
        filter.setName("testName");
        filter.setCategory("testCategory");
        filter.setLatitude(10.0);
        filter.setLongitude(20.0);

        // When
        Specification<PointOfInterest> spec = PoiSpecifications.filter(filter);

        // Then
        assertNotNull(spec);

        CriteriaBuilder cb = mock(CriteriaBuilder.class);
        CriteriaQuery<PointOfInterest> query = mock(CriteriaQuery.class);
        Root<PointOfInterest> root = mock(Root.class);

        when(cb.conjunction()).thenReturn(mock(jakarta.persistence.criteria.Predicate.class));
        when(cb.and(any(), any())).thenReturn(mock(jakarta.persistence.criteria.Predicate.class));
        when(cb.like(any(), anyString())).thenReturn(mock(jakarta.persistence.criteria.Predicate.class));
        when(cb.equal(any(), any())).thenReturn(mock(jakarta.persistence.criteria.Predicate.class));
        when(root.get(anyString())).thenReturn(mock(jakarta.persistence.criteria.Path.class));

        assertDoesNotThrow(() -> {
            var predicate = spec.toPredicate(root, query, cb);
            assertNotNull(predicate);
        });
    }
}

