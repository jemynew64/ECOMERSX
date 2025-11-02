package com.ProyetoXx.ECOMERSX.exception;

/**
 * Excepción para problemas de autenticación.
 * Casos típicos:
 *  - Credenciales inválidas o token faltante/expirado.
 *  - Cuando la capa de seguridad determina que el usuario no está autenticado.
 */
public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}

