package com.franquicia.accenture.application.mapper;

import com.franquicia.accenture.application.dto.response.ProductoResponseDto;
import com.franquicia.accenture.domain.model.ProductoModel;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-15T03:04:16-0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.4.jar, environment: Java 17.0.9 (Amazon.com Inc.)"
)
@Component
public class IProductoResponseMapperImpl implements IProductoResponseMapper {

    @Override
    public ProductoResponseDto toResponseDto(ProductoModel productoModel) {
        if ( productoModel == null ) {
            return null;
        }

        ProductoResponseDto.ProductoResponseDtoBuilder productoResponseDto = ProductoResponseDto.builder();

        productoResponseDto.id( productoModel.getId() );
        productoResponseDto.nombre( productoModel.getNombre() );
        productoResponseDto.stock( productoModel.getStock() );
        productoResponseDto.sucursalId( productoModel.getSucursalId() );

        return productoResponseDto.build();
    }
}
