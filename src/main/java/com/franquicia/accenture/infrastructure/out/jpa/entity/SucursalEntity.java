package com.franquicia.accenture.infrastructure.out.jpa.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("sucursales")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SucursalEntity {

    @Id
    private Long id;
    private String nombre;
    private Long franquiciaId;
}
