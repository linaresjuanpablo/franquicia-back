package com.franquicia.accenture.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SucursalModel {

    private Long id;
    private String nombre;
    private Long franquiciaId;
    private List<ProductoModel> productos;
}
