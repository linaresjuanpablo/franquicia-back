package com.franquicia.accenture.infrastructure.out.jpa.mapper;

import com.franquicia.accenture.domain.model.ProductoModel;
import com.franquicia.accenture.infrastructure.out.jpa.entity.ProductoEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-15T03:04:16-0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.4.jar, environment: Java 17.0.9 (Amazon.com Inc.)"
)
@Component
public class IProductoEntityMapperImpl implements IProductoEntityMapper {

    @Override
    public ProductoEntity toEntity(ProductoModel productoModel) {
        if ( productoModel == null ) {
            return null;
        }

        ProductoEntity.ProductoEntityBuilder productoEntity = ProductoEntity.builder();

        productoEntity.id( productoModel.getId() );
        productoEntity.nombre( productoModel.getNombre() );
        productoEntity.stock( productoModel.getStock() );
        productoEntity.sucursalId( productoModel.getSucursalId() );

        return productoEntity.build();
    }

    @Override
    public ProductoModel toModel(ProductoEntity productoEntity) {
        if ( productoEntity == null ) {
            return null;
        }

        ProductoModel.ProductoModelBuilder productoModel = ProductoModel.builder();

        productoModel.id( productoEntity.getId() );
        productoModel.nombre( productoEntity.getNombre() );
        productoModel.stock( productoEntity.getStock() );
        productoModel.sucursalId( productoEntity.getSucursalId() );

        return productoModel.build();
    }
}
