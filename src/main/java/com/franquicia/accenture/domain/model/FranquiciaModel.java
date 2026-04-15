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
public class FranquiciaModel {

    private Long id;
    private String nombre;
    private List<SucursalModel> sucursales;
}
