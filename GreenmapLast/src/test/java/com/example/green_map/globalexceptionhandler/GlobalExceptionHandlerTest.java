package com.example.green_map.globalexceptionhandler;

import com.example.green_map.exceptions.PoiNotFoundException;
import com.example.green_map.exceptions.DuplicatePoiException;
import com.example.green_map.exceptions.GlobalExceptionHandler;
import com.example.green_map.security.exceptions.InvalidCredentialsException;
import com.example.green_map.security.exceptions.UserAlreadyExistsException;
import com.example.green_map.security.exceptions.UserNotFoundException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Path;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler;

    @BeforeEach
    public void setUp() {
        handler = new GlobalExceptionHandler();
    }

    @Test
    public void testHandlePoiNotFoundException() {
        // Given
        PoiNotFoundException ex = new PoiNotFoundException(999L);

        // When
        ResponseEntity<String> response = handler.handlePoiNotFoundException(ex);

        // Then
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("POI not found with id: 999", response.getBody());
    }

    @Test
    public void testHandleDuplicatePoiException() {
        // Given
        DuplicatePoiException ex = new DuplicatePoiException("Duplicate POI entry");

        // When
        ResponseEntity<String> response = handler.handleDuplicatePoiException(ex);

        // Then
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertEquals("Duplicate POI entry", response.getBody());
    }

    @Test
    public void testHandleEmptyResultException() {
        // Given
        EmptyResultDataAccessException ex = new EmptyResultDataAccessException(1);

        // When
        ResponseEntity<String> response = handler.handleEmptyResultException(ex);

        // Then
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("POI not found (EmptyResultDataAccessException)", response.getBody());
    }

    @Test
    public void testHandleMethodArgumentNotValidException() {
        // Given
        BindingResult bindingResult = mock(BindingResult.class);
        List<FieldError> fieldErrors = List.of(
                new FieldError("poiDTO", "name", "must not be blank"),
                new FieldError("poiDTO", "location", "must not be null")
        );

        when(bindingResult.getAllErrors()).thenReturn(new ArrayList<>(fieldErrors));

        MethodArgumentNotValidException ex = mock(MethodArgumentNotValidException.class);
        when(ex.getBindingResult()).thenReturn(bindingResult);

        // When
        ResponseEntity<Map<String, String>> response = handler.handleValidationExceptions(ex);

        // Then
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        Map<String, String> errors = response.getBody();

        assertNotNull(errors);
        assertEquals(2, errors.size());
        assertEquals("must not be blank", errors.get("name"));
        assertEquals("must not be null", errors.get("location"));
    }

    @Test
    public void testHandleGenericException() {
        // Given
        Exception ex = new Exception("Unexpected error");

        // When
        ResponseEntity<String> response = handler.handleGenericException(ex);

        // Then
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertTrue(response.getBody().contains("Unexpected error occurred"));
    }

    @Test
    public void testHandleConstraintViolationException() {
        // Given
        Path mockPath = mock(Path.class);
        when(mockPath.toString()).thenReturn("fieldName");

        ConstraintViolation<?> violation = mock(ConstraintViolation.class);
        when(violation.getPropertyPath()).thenReturn(mockPath);
        when(violation.getMessage()).thenReturn("must not be null");

        Set<ConstraintViolation<?>> violations = new HashSet<>();
        violations.add(violation);
        ConstraintViolationException ex = new ConstraintViolationException(violations);

        GlobalExceptionHandler handler = new GlobalExceptionHandler();

        // When
        ResponseEntity<Map<String, String>> response = handler.handleConstraintViolationException(ex);

        // Then
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("must not be null", response.getBody().get("fieldName"));
    }

    @Test
    public void testHandleUserAlreadyExistsException() {
        // Given
        UserAlreadyExistsException ex = new UserAlreadyExistsException("existingUser");

        // When
        ResponseEntity<String> response = handler.handleUserAlreadyExists(ex);

        // Then
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertEquals("Username already exists: existingUser", response.getBody());
    }

    @Test
    public void testHandleUserNotFoundException() {
        // Given
        UserNotFoundException ex = new UserNotFoundException("missingUser");

        // When
        ResponseEntity<String> response = handler.handleUserNotFound(ex);

        // Then
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("User not found: missingUser", response.getBody());
    }

    @Test
    public void testHandleInvalidCredentialsException() {
        // Given
        InvalidCredentialsException ex = new InvalidCredentialsException();

        // When
        ResponseEntity<String> response = handler.handleInvalidCredentials(ex);

        // Then
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertEquals("Invalid username or password.", response.getBody());
    }
    @Test
    public void testHandleInvalidCredentialsException_withCustomMessage() {
        // Given
        InvalidCredentialsException ex = new InvalidCredentialsException("Custom error message");

        // When
        ResponseEntity<String> response = handler.handleInvalidCredentials(ex);

        // Then
        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertEquals("Custom error message", response.getBody());
    }

}

