package com.ProyetoXx.ECOMERSX.exception;

/**
 * Excepción para conflictos de estado o duplicados.
 * Casos típicos:
 *  - Intentar crear un recurso con una clave única que ya existe (email, sku, etc.).
 *  - Intentar realizar una operación que entra en conflicto con el estado actual del recurso.
 */
public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }
}

