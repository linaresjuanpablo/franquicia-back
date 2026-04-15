package com.franquicia.accenture.domain.usecase;

import com.franquicia.accenture.domain.api.IProductoServicePort;
import com.franquicia.accenture.domain.exception.ProductoNoEncontradoException;
import com.franquicia.accenture.domain.exception.SucursalNoEncontradaException;
import com.franquicia.accenture.domain.model.ProductoModel;
import com.franquicia.accenture.domain.spi.IProductoPersistencePort;
import com.franquicia.accenture.domain.spi.ISucursalPersistencePort;
import reactor.core.publisher.Mono;

public class ProductoUseCase implements IProductoServicePort {

    private final ISucursalPersistencePort sucursalPersistencePort;
    private final IProductoPersistencePort productoPersistencePort;

    public ProductoUseCase(ISucursalPersistencePort sucursalPersistencePort,
                           IProductoPersistencePort productoPersistencePort) {
        this.sucursalPersistencePort = sucursalPersistencePort;
        this.productoPersistencePort = productoPersistencePort;
    }

    @Override
    public Mono<ProductoModel> agregarProducto(Long sucursalId, ProductoModel productoModel) {
        return sucursalPersistencePort.buscarPorId(sucursalId)
                .switchIfEmpty(Mono.error(new SucursalNoEncontradaException(sucursalId)))
                .flatMap(s -> {
                    productoModel.setSucursalId(sucursalId);
                    return productoPersistencePort.guardar(productoModel);
                });
    }

    @Override
    public Mono<Void> eliminarProducto(Long sucursalId, Long productoId) {
        return sucursalPersistencePort.buscarPorId(sucursalId)
                .switchIfEmpty(Mono.error(new SucursalNoEncontradaException(sucursalId)))
                .then(productoPersistencePort.buscarPorId(productoId))
                .switchIfEmpty(Mono.error(new ProductoNoEncontradoException(productoId)))
                .flatMap(p -> productoPersistencePort.eliminar(productoId));
    }

    @Override
    public Mono<Void> actualizarStock(Long id, Integer nuevoStock) {
        return productoPersistencePort.buscarPorId(id)
                .switchIfEmpty(Mono.error(new ProductoNoEncontradoException(id)))
                .flatMap(producto -> {
                    producto.setStock(nuevoStock);
                    return productoPersistencePort.guardar(producto);
                })
                .then();
    }

    @Override
    public Mono<Void> actualizarNombreProducto(Long id, String nuevoNombre) {
        return productoPersistencePort.buscarPorId(id)
                .switchIfEmpty(Mono.error(new ProductoNoEncontradoException(id)))
                .flatMap(producto -> {
                    producto.setNombre(nuevoNombre);
                    return productoPersistencePort.guardar(producto);
                })
                .then();
    }
}
