package com.ProyetoXx.ECOMERSX.exception;

/**
 * Excepción lanzada cuando un recurso solicitado no existe.
 * Casos típicos:
 *  - Buscar un Producto por id y no existir: "Producto no encontrado".
 *  - Consultar una Orden con id inválido.
 *
 * Se extiende de RuntimeException para que pueda propagarse y ser
 * manejada por un controlador global (@RestControllerAdvice).
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException() {
        super();
    }

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

}

