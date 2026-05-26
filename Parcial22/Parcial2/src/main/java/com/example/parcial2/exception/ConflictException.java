package com.example.parcial2.exception;

/**
 * Se lanza ante un conflicto: nombre duplicado, proveedor con artículos al eliminar, etc.
 * Mapea a HTTP 409.
 */
public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }
}
