package com.example.green_map.exceptions;


public class PoiNotFoundException extends RuntimeException {

    public PoiNotFoundException(Long id) {
        super("POI not found with id: " + id);
    }
}

