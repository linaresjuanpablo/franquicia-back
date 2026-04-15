package com.franquicia.accenture.application.mapper;

import com.franquicia.accenture.application.dto.response.SucursalResponseDto;
import com.franquicia.accenture.domain.model.SucursalModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {IProductoResponseMapper.class})
public interface ISucursalResponseMapper {

    SucursalResponseDto toResponseDto(SucursalModel sucursalModel);
}
