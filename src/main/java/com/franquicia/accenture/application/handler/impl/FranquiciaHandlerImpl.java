package com.franquicia.accenture.application.handler.impl;

import com.franquicia.accenture.application.dto.request.FranquiciaRequestDto;
import com.franquicia.accenture.application.dto.request.NombreUpdateRequestDto;
import com.franquicia.accenture.application.dto.response.FranquiciaResponseDto;
import com.franquicia.accenture.application.dto.response.TopProductoResponseDto;
import com.franquicia.accenture.application.handler.IFranquiciaHandler;
import com.franquicia.accenture.application.mapper.IFranquiciaRequestMapper;
import com.franquicia.accenture.application.mapper.IFranquiciaResponseMapper;
import com.franquicia.accenture.application.mapper.ITopProductoResponseMapper;
import com.franquicia.accenture.domain.api.IFranquiciaServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class FranquiciaHandlerImpl implements IFranquiciaHandler {

    private final IFranquiciaServicePort franquiciaServicePort;
    private final IFranquiciaRequestMapper franquiciaRequestMapper;
    private final IFranquiciaResponseMapper franquiciaResponseMapper;
    private final ITopProductoResponseMapper topProductoResponseMapper;

    @Override
    public Mono<FranquiciaResponseDto> agregarFranquicia(FranquiciaRequestDto franquiciaRequestDto) {
        return franquiciaServicePort.agregarFranquicia(franquiciaRequestMapper.toModel(franquiciaRequestDto))
                .map(franquiciaResponseMapper::toResponseDto);
    }

    @Override
    public Mono<Void> actualizarNombreFranquicia(Long id, NombreUpdateRequestDto nombreUpdateRequestDto) {
        return franquiciaServicePort.actualizarNombreFranquicia(id, nombreUpdateRequestDto.getNombre());
    }

    @Override
    public Flux<TopProductoResponseDto> obtenerTopProductosPorSucursal(Long franquiciaId) {
        return franquiciaServicePort.obtenerTopProductosPorSucursal(franquiciaId)
                .map(topProductoResponseMapper::toResponseDto);
    }
}
