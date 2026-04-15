package com.franquicia.accenture.domain.exception;

public class FranquiciaNoEncontradaException extends DomainException {

    public FranquiciaNoEncontradaException(Long id) {
        super("Franquicia no encontrada con id: " + id);
    }

    public FranquiciaNoEncontradaException(String message) {
        super(message);
    }
}
