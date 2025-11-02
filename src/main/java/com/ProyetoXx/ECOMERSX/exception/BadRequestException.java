package com.ProyetoXx.ECOMERSX.exception;

/**
 * Excepción para solicitudes inválidas por parte del cliente.
 * Casos típicos:
 *  - Datos faltantes o formato incorrecto en una petición de negocio.
 *  - Reglas de validación de negocio que hacen que la petición sea inválida.
 */
public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}

