package com.franquicia.accenture.domain.spi;

import com.franquicia.accenture.domain.model.SucursalModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ISucursalPersistencePort {

    Mono<SucursalModel> guardar(SucursalModel sucursalModel);

    Mono<SucursalModel> buscarPorId(Long id);

    Flux<SucursalModel> buscarPorFranquiciaId(Long franquiciaId);
}
