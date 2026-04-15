package com.franquicia.accenture.infrastructure.exceptionhandler;

public enum ExceptionResponse {

    DOMAIN_EXCEPTION("Error de dominio"),
    VALIDATION_ERROR("Error de validación"),
    NOT_FOUND("Recurso no encontrado"),
    INTERNAL_SERVER_ERROR("Error interno del servidor");

    private final String message;

    ExceptionResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
