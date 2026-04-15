package com.franquicia.accenture.domain.spi;

import com.franquicia.accenture.domain.model.FranquiciaModel;
import reactor.core.publisher.Mono;

public interface IFranquiciaPersistencePort {

    Mono<FranquiciaModel> guardar(FranquiciaModel franquiciaModel);

    Mono<FranquiciaModel> buscarPorId(Long id);
}
