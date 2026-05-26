package com.example.parcial2.exception;

/**
 * Se lanza cuando una entidad no es encontrada. Mapea a HTTP 404.
 */
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
