package com.franquicia.accenture.infrastructure.out.jpa.mapper;

import com.franquicia.accenture.domain.model.SucursalModel;
import com.franquicia.accenture.infrastructure.out.jpa.entity.SucursalEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ISucursalEntityMapper {

    SucursalEntity toEntity(SucursalModel sucursalModel);

    @Mapping(target = "productos", ignore = true)
    SucursalModel toModel(SucursalEntity sucursalEntity);
}
