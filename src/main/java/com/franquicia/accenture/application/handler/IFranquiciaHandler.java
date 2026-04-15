package com.franquicia.accenture.application.handler;

import com.franquicia.accenture.application.dto.request.FranquiciaRequestDto;
import com.franquicia.accenture.application.dto.request.NombreUpdateRequestDto;
import com.franquicia.accenture.application.dto.response.FranquiciaResponseDto;
import com.franquicia.accenture.application.dto.response.TopProductoResponseDto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IFranquiciaHandler {

    Mono<FranquiciaResponseDto> agregarFranquicia(FranquiciaRequestDto franquiciaRequestDto);

    Mono<Void> actualizarNombreFranquicia(Long id, NombreUpdateRequestDto nombreUpdateRequestDto);

    Flux<TopProductoResponseDto> obtenerTopProductosPorSucursal(Long franquiciaId);
}
