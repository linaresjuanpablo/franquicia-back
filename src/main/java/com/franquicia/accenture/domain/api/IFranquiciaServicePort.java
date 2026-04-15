package com.franquicia.accenture.domain.api;

import com.franquicia.accenture.domain.model.FranquiciaModel;
import com.franquicia.accenture.domain.model.TopProductoModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IFranquiciaServicePort {

    Mono<FranquiciaModel> agregarFranquicia(FranquiciaModel franquiciaModel);

    Mono<Void> actualizarNombreFranquicia(Long id, String nuevoNombre);

    Flux<TopProductoModel> obtenerTopProductosPorSucursal(Long franquiciaId);
}
