package com.franquicia.accenture.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SucursalResponseDto {

    private Long id;
    private String nombre;
    private Long franquiciaId;
    private List<ProductoResponseDto> productos;
}
