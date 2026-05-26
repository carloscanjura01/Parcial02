package com.example.parcial2.exception;

/**
 * Se lanza cuando se incumple una regla de negocio
 * (proveedor inactivo, tipo de artículo no coincide con tipo de proveedor, etc.).
 * Mapea a HTTP 422.
 */
public class BusinessRuleException extends RuntimeException {
    public BusinessRuleException(String message) {
        super(message);
    }
}
