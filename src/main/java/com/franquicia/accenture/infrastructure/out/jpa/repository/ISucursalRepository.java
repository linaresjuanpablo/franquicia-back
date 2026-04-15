package com.franquicia.accenture.infrastructure.out.jpa.repository;

import com.franquicia.accenture.infrastructure.out.jpa.entity.SucursalEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface ISucursalRepository extends ReactiveCrudRepository<SucursalEntity, Long> {

    Flux<SucursalEntity> findByFranquiciaId(Long franquiciaId);
}
