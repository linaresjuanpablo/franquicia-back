package com.franquicia.accenture.application.mapper;

import com.franquicia.accenture.application.dto.response.FranquiciaResponseDto;
import com.franquicia.accenture.domain.model.FranquiciaModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {ISucursalResponseMapper.class})
public interface IFranquiciaResponseMapper {

    FranquiciaResponseDto toResponseDto(FranquiciaModel franquiciaModel);
}
