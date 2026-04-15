package com.franquicia.accenture.infrastructure.input.rest;

import com.franquicia.accenture.application.dto.request.NombreUpdateRequestDto;
import com.franquicia.accenture.application.dto.request.ProductoRequestDto;
import com.franquicia.accenture.application.dto.request.StockUpdateRequestDto;
import com.franquicia.accenture.application.dto.response.ProductoResponseDto;
import com.franquicia.accenture.application.handler.IProductoHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/producto")
@RequiredArgsConstructor
@Tag(name = "Producto", description = "API para gestión de productos")
public class ProductoRestController {

    private final IProductoHandler productoHandler;

    @PostMapping("/sucursal/{sucursalId}")
    @Operation(summary = "Agregar un nuevo producto a una sucursal")
    public Mono<ResponseEntity<ApiResponse<ProductoResponseDto>>> agregarProducto(
            @PathVariable Long sucursalId,
            @Valid @RequestBody ProductoRequestDto productoRequestDto) {
        return productoHandler.agregarProducto(sucursalId, productoRequestDto)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED)
                        .body(ApiResponse.of("Producto creado exitosamente", response)));
    }

    @DeleteMapping("/sucursal/{sucursalId}/{productoId}")
    @Operation(summary = "Eliminar un producto de una sucursal")
    public Mono<ResponseEntity<ApiResponse<Void>>> eliminarProducto(
            @PathVariable Long sucursalId,
            @PathVariable Long productoId) {
        return productoHandler.eliminarProducto(sucursalId, productoId)
                .thenReturn(ResponseEntity.ok(ApiResponse.<Void>of("El producto fue eliminado con exito")));
    }

    @PatchMapping("/{id}/stock")
    @Operation(summary = "Actualizar el stock de un producto")
    public Mono<ResponseEntity<ApiResponse<Void>>> actualizarStock(
            @PathVariable Long id,
            @Valid @RequestBody StockUpdateRequestDto stockUpdateRequestDto) {
        return productoHandler.actualizarStock(id, stockUpdateRequestDto)
                .thenReturn(ResponseEntity.ok(ApiResponse.<Void>of("Stock del producto actualizado exitosamente")));
    }

    @PatchMapping("/{id}/nombre")
    @Operation(summary = "Actualizar el nombre de un producto")
    public Mono<ResponseEntity<ApiResponse<Void>>> actualizarNombreProducto(
            @PathVariable Long id,
            @Valid @RequestBody NombreUpdateRequestDto nombreUpdateRequestDto) {
        return productoHandler.actualizarNombreProducto(id, nombreUpdateRequestDto)
                .thenReturn(ResponseEntity.ok(ApiResponse.<Void>of("Nombre del producto actualizado exitosamente")));
    }
}
