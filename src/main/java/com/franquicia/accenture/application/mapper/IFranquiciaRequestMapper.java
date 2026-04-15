package com.franquicia.accenture.application.mapper;

import com.franquicia.accenture.application.dto.request.FranquiciaRequestDto;
import com.franquicia.accenture.domain.model.FranquiciaModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IFranquiciaRequestMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "sucursales", ignore = true)
    FranquiciaModel toModel(FranquiciaRequestDto franquiciaRequestDto);
}
