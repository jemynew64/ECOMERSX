package com.ProyetoXx.ECOMERSX.exception;

/**
 * Excepción para problemas de autorización (acceso denegado).
 * Casos típicos:
 *  - Usuario autenticado pero sin permisos para realizar una acción (403 Forbidden).
 *  - Intento de acceso a un recurso restringido por rol o propietario.
 */
public class ForbiddenException extends RuntimeException {
    public ForbiddenException(String message) {
        super(message);
    }
}
