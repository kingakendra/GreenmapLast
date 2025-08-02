package com.example.green_map.security.exceptions;

public class InvalidJwtTokenException extends RuntimeException {
  public InvalidJwtTokenException(String message, Throwable cause) {
    super(message, cause);
  }
}