package com.franquicia.accenture.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductoResponseDto {

    private Long id;
    private String nombre;
    private Integer stock;
    private Long sucursalId;
}
