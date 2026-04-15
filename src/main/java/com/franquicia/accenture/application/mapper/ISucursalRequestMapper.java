package com.franquicia.accenture.application.mapper;

import com.franquicia.accenture.application.dto.request.SucursalRequestDto;
import com.franquicia.accenture.domain.model.SucursalModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ISucursalRequestMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "franquiciaId", ignore = true)
    @Mapping(target = "productos", ignore = true)
    SucursalModel toModel(SucursalRequestDto sucursalRequestDto);
}
