package com.franquicia.accenture.application.mapper;

import com.franquicia.accenture.application.dto.request.ProductoRequestDto;
import com.franquicia.accenture.domain.model.ProductoModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IProductoRequestMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "sucursalId", ignore = true)
    ProductoModel toModel(ProductoRequestDto productoRequestDto);
}
