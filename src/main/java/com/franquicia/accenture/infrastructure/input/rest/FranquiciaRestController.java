package com.franquicia.accenture.infrastructure.input.rest;

import com.franquicia.accenture.application.dto.request.FranquiciaRequestDto;
import com.franquicia.accenture.application.dto.request.NombreUpdateRequestDto;
import com.franquicia.accenture.application.dto.response.FranquiciaResponseDto;
import com.franquicia.accenture.application.dto.response.TopProductoResponseDto;
import com.franquicia.accenture.application.handler.IFranquiciaHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/v1/franquicia")
@RequiredArgsConstructor
@Tag(name = "Franquicia", description = "API para gestión de franquicias")
public class FranquiciaRestController {

    private final IFranquiciaHandler franquiciaHandler;

    @PostMapping("/")
    @Operation(summary = "Agregar una nueva franquicia")
    public Mono<ResponseEntity<ApiResponse<FranquiciaResponseDto>>> agregarFranquicia(
            @Valid @RequestBody FranquiciaRequestDto franquiciaRequestDto) {
        return franquiciaHandler.agregarFranquicia(franquiciaRequestDto)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED)
                        .body(ApiResponse.of("Franquicia creada exitosamente", response)));
    }

    @PatchMapping("/{id}/nombre")
    @Operation(summary = "Actualizar el nombre de una franquicia")
    public Mono<ResponseEntity<ApiResponse<Void>>> actualizarNombreFranquicia(
            @PathVariable Long id,
            @Valid @RequestBody NombreUpdateRequestDto nombreUpdateRequestDto) {
        return franquiciaHandler.actualizarNombreFranquicia(id, nombreUpdateRequestDto)
                .thenReturn(ResponseEntity.ok(ApiResponse.<Void>of("Nombre de franquicia actualizado exitosamente")));
    }

    @GetMapping("/{id}/top-productos")
    @Operation(summary = "Obtener el producto con mayor stock por sucursal para una franquicia")
    public Mono<ResponseEntity<ApiResponse<List<TopProductoResponseDto>>>> obtenerTopProductosPorSucursal(
            @PathVariable Long id) {
        return franquiciaHandler.obtenerTopProductosPorSucursal(id)
                .collectList()
                .map(topProductos -> ResponseEntity.ok(
                        ApiResponse.of("Top productos por sucursal obtenidos exitosamente", topProductos)));
    }
}
