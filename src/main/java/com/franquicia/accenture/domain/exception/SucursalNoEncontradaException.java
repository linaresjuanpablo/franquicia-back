package com.franquicia.accenture.domain.exception;

public class SucursalNoEncontradaException extends DomainException {

    public SucursalNoEncontradaException(Long id) {
        super("Sucursal no encontrada con id: " + id);
    }

    public SucursalNoEncontradaException(String message) {
        super(message);
    }
}
