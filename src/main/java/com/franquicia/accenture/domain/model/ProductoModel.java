package com.franquicia.accenture.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductoModel {

    private Long id;
    private String nombre;
    private Integer stock;
    private Long sucursalId;
}
