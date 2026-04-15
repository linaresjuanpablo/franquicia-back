package com.franquicia.accenture.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TopProductoResponseDto {

    private SucursalResponseDto sucursal;
    private ProductoResponseDto producto;
}
