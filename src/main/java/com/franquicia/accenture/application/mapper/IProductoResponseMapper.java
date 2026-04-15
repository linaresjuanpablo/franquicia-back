package com.franquicia.accenture.application.mapper;

import com.franquicia.accenture.application.dto.response.ProductoResponseDto;
import com.franquicia.accenture.domain.model.ProductoModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IProductoResponseMapper {

    ProductoResponseDto toResponseDto(ProductoModel productoModel);
}
