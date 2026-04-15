package com.franquicia.accenture.application.handler.impl;

import com.franquicia.accenture.application.dto.request.NombreUpdateRequestDto;
import com.franquicia.accenture.application.dto.request.ProductoRequestDto;
import com.franquicia.accenture.application.dto.request.StockUpdateRequestDto;
import com.franquicia.accenture.application.dto.response.ProductoResponseDto;
import com.franquicia.accenture.application.handler.IProductoHandler;
import com.franquicia.accenture.application.mapper.IProductoRequestMapper;
import com.franquicia.accenture.application.mapper.IProductoResponseMapper;
import com.franquicia.accenture.domain.api.IProductoServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductoHandlerImpl implements IProductoHandler {

    private final IProductoServicePort productoServicePort;
    private final IProductoRequestMapper productoRequestMapper;
    private final IProductoResponseMapper productoResponseMapper;

    @Override
    public Mono<ProductoResponseDto> agregarProducto(Long sucursalId, ProductoRequestDto productoRequestDto) {
        return productoServicePort.agregarProducto(sucursalId, productoRequestMapper.toModel(productoRequestDto))
                .map(productoResponseMapper::toResponseDto);
    }

    @Override
    public Mono<Void> eliminarProducto(Long sucursalId, Long productoId) {
        return productoServicePort.eliminarProducto(sucursalId, productoId);
    }

    @Override
    public Mono<Void> actualizarStock(Long id, StockUpdateRequestDto stockUpdateRequestDto) {
        return productoServicePort.actualizarStock(id, stockUpdateRequestDto.getStock());
    }

    @Override
    public Mono<Void> actualizarNombreProducto(Long id, NombreUpdateRequestDto nombreUpdateRequestDto) {
        return productoServicePort.actualizarNombreProducto(id, nombreUpdateRequestDto.getNombre());
    }
}
