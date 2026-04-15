package com.franquicia.accenture.infrastructure.out.jpa.repository;

import com.franquicia.accenture.infrastructure.out.jpa.entity.ProductoEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface IProductoRepository extends ReactiveCrudRepository<ProductoEntity, Long> {

    Mono<ProductoEntity> findFirstBySucursalIdOrderByStockDesc(Long sucursalId);
}
