package com.franquicia.accenture.domain.api;

import com.franquicia.accenture.domain.model.ProductoModel;
import reactor.core.publisher.Mono;

public interface IProductoServicePort {

    Mono<ProductoModel> agregarProducto(Long sucursalId, ProductoModel productoModel);

    Mono<Void> eliminarProducto(Long sucursalId, Long productoId);

    Mono<Void> actualizarStock(Long id, Integer nuevoStock);

    Mono<Void> actualizarNombreProducto(Long id, String nuevoNombre);
}
