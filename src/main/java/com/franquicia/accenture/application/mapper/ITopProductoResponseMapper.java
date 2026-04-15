package com.franquicia.accenture.application.mapper;

import com.franquicia.accenture.application.dto.response.TopProductoResponseDto;
import com.franquicia.accenture.domain.model.TopProductoModel;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ISucursalResponseMapper.class, IProductoResponseMapper.class})
public interface ITopProductoResponseMapper {

    TopProductoResponseDto toResponseDto(TopProductoModel topProductoModel);

    List<TopProductoResponseDto> toResponseDtoList(List<TopProductoModel> topProductoModels);
}
