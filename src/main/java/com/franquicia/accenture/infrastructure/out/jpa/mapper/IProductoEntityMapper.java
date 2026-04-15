package com.franquicia.accenture.infrastructure.out.jpa.mapper;

import com.franquicia.accenture.domain.model.ProductoModel;
import com.franquicia.accenture.infrastructure.out.jpa.entity.ProductoEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IProductoEntityMapper {

    ProductoEntity toEntity(ProductoModel productoModel);

    ProductoModel toModel(ProductoEntity productoEntity);
}
