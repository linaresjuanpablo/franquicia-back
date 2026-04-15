package com.franquicia.accenture.domain.spi;

import com.franquicia.accenture.domain.model.ProductoModel;
import reactor.core.publisher.Mono;

public interface IProductoPersistencePort {

    Mono<ProductoModel> guardar(ProductoModel productoModel);

    Mono<ProductoModel> buscarPorId(Long id);

    Mono<Void> eliminar(Long id);

    Mono<ProductoModel> buscarTopPorSucursalId(Long sucursalId);
}
