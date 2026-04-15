package com.franquicia.accenture.infrastructure.out.jpa.mapper;

import com.franquicia.accenture.domain.model.FranquiciaModel;
import com.franquicia.accenture.infrastructure.out.jpa.entity.FranquiciaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IFranquiciaEntityMapper {

    FranquiciaEntity toEntity(FranquiciaModel franquiciaModel);

    @Mapping(target = "sucursales", ignore = true)
    FranquiciaModel toModel(FranquiciaEntity franquiciaEntity);
}
