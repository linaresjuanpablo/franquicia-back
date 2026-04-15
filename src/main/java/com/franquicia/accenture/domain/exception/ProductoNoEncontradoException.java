package com.franquicia.accenture.domain.exception;

public class ProductoNoEncontradoException extends DomainException {

    public ProductoNoEncontradoException(Long id) {
        super("Producto no encontrado con id: " + id);
    }

    public ProductoNoEncontradoException(String message) {
        super(message);
    }
}
