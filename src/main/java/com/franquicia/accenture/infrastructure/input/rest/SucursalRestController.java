package com.franquicia.accenture.infrastructure.input.rest;

import com.franquicia.accenture.application.dto.request.NombreUpdateRequestDto;
import com.franquicia.accenture.application.dto.request.SucursalRequestDto;
import com.franquicia.accenture.application.dto.response.SucursalResponseDto;
import com.franquicia.accenture.application.handler.ISucursalHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/sucursal")
@RequiredArgsConstructor
@Tag(name = "Sucursal", description = "API para gestión de sucursales")
public class SucursalRestController {

    private final ISucursalHandler sucursalHandler;

    @PostMapping("/franquicia/{franquiciaId}")
    @Operation(summary = "Agregar una nueva sucursal a una franquicia")
    public Mono<ResponseEntity<ApiResponse<SucursalResponseDto>>> agregarSucursal(
            @PathVariable Long franquiciaId,
            @Valid @RequestBody SucursalRequestDto sucursalRequestDto) {
        return sucursalHandler.agregarSucursal(franquiciaId, sucursalRequestDto)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED)
                        .body(ApiResponse.of("Sucursal creada exitosamente", response)));
    }

    @PatchMapping("/{id}/nombre")
    @Operation(summary = "Actualizar el nombre de una sucursal")
    public Mono<ResponseEntity<ApiResponse<Void>>> actualizarNombreSucursal(
            @PathVariable Long id,
            @Valid @RequestBody NombreUpdateRequestDto nombreUpdateRequestDto) {
        return sucursalHandler.actualizarNombreSucursal(id, nombreUpdateRequestDto)
                .thenReturn(ResponseEntity.ok(ApiResponse.<Void>of("Nombre de sucursal actualizado exitosamente")));
    }
}
