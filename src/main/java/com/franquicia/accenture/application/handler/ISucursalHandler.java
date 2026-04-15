package com.franquicia.accenture.application.handler;

import com.franquicia.accenture.application.dto.request.NombreUpdateRequestDto;
import com.franquicia.accenture.application.dto.request.SucursalRequestDto;
import com.franquicia.accenture.application.dto.response.SucursalResponseDto;
import reactor.core.publisher.Mono;

public interface ISucursalHandler {

    Mono<SucursalResponseDto> agregarSucursal(Long franquiciaId, SucursalRequestDto sucursalRequestDto);

    Mono<Void> actualizarNombreSucursal(Long id, NombreUpdateRequestDto nombreUpdateRequestDto);
}
