package com.franquicia.accenture.application.handler.impl;

import com.franquicia.accenture.application.dto.request.NombreUpdateRequestDto;
import com.franquicia.accenture.application.dto.request.SucursalRequestDto;
import com.franquicia.accenture.application.dto.response.SucursalResponseDto;
import com.franquicia.accenture.application.handler.ISucursalHandler;
import com.franquicia.accenture.application.mapper.ISucursalRequestMapper;
import com.franquicia.accenture.application.mapper.ISucursalResponseMapper;
import com.franquicia.accenture.domain.api.ISucursalServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class SucursalHandlerImpl implements ISucursalHandler {

    private final ISucursalServicePort sucursalServicePort;
    private final ISucursalRequestMapper sucursalRequestMapper;
    private final ISucursalResponseMapper sucursalResponseMapper;

    @Override
    public Mono<SucursalResponseDto> agregarSucursal(Long franquiciaId, SucursalRequestDto sucursalRequestDto) {
        return sucursalServicePort.agregarSucursal(franquiciaId, sucursalRequestMapper.toModel(sucursalRequestDto))
                .map(sucursalResponseMapper::toResponseDto);
    }

    @Override
    public Mono<Void> actualizarNombreSucursal(Long id, NombreUpdateRequestDto nombreUpdateRequestDto) {
        return sucursalServicePort.actualizarNombreSucursal(id, nombreUpdateRequestDto.getNombre());
    }
}
