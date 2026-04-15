package com.franquicia.accenture.application.mapper;

import com.franquicia.accenture.application.dto.response.ProductoResponseDto;
import com.franquicia.accenture.application.dto.response.SucursalResponseDto;
import com.franquicia.accenture.domain.model.ProductoModel;
import com.franquicia.accenture.domain.model.SucursalModel;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-15T03:04:16-0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.4.jar, environment: Java 17.0.9 (Amazon.com Inc.)"
)
@Component
public class ISucursalResponseMapperImpl implements ISucursalResponseMapper {

    @Autowired
    private IProductoResponseMapper iProductoResponseMapper;

    @Override
    public SucursalResponseDto toResponseDto(SucursalModel sucursalModel) {
        if ( sucursalModel == null ) {
            return null;
        }

        SucursalResponseDto.SucursalResponseDtoBuilder sucursalResponseDto = SucursalResponseDto.builder();

        sucursalResponseDto.id( sucursalModel.getId() );
        sucursalResponseDto.nombre( sucursalModel.getNombre() );
        sucursalResponseDto.franquiciaId( sucursalModel.getFranquiciaId() );
        sucursalResponseDto.productos( productoModelListToProductoResponseDtoList( sucursalModel.getProductos() ) );

        return sucursalResponseDto.build();
    }

    protected List<ProductoResponseDto> productoModelListToProductoResponseDtoList(List<ProductoModel> list) {
        if ( list == null ) {
            return null;
        }

        List<ProductoResponseDto> list1 = new ArrayList<ProductoResponseDto>( list.size() );
        for ( ProductoModel productoModel : list ) {
            list1.add( iProductoResponseMapper.toResponseDto( productoModel ) );
        }

        return list1;
    }
}
