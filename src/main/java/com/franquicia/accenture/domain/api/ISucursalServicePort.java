package com.franquicia.accenture.domain.api;

import com.franquicia.accenture.domain.model.SucursalModel;
import reactor.core.publisher.Mono;

public interface ISucursalServicePort {

    Mono<SucursalModel> agregarSucursal(Long franquiciaId, SucursalModel sucursalModel);

    Mono<Void> actualizarNombreSucursal(Long id, String nuevoNombre);
}
