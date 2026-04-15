package com.franquicia.accenture.application.handler;

import com.franquicia.accenture.application.dto.request.NombreUpdateRequestDto;
import com.franquicia.accenture.application.dto.request.ProductoRequestDto;
import com.franquicia.accenture.application.dto.request.StockUpdateRequestDto;
import com.franquicia.accenture.application.dto.response.ProductoResponseDto;
import reactor.core.publisher.Mono;

public interface IProductoHandler {

    Mono<ProductoResponseDto> agregarProducto(Long sucursalId, ProductoRequestDto productoRequestDto);

    Mono<Void> eliminarProducto(Long sucursalId, Long productoId);

    Mono<Void> actualizarStock(Long id, StockUpdateRequestDto stockUpdateRequestDto);

    Mono<Void> actualizarNombreProducto(Long id, NombreUpdateRequestDto nombreUpdateRequestDto);
}
