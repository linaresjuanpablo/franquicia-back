package com.franquicia.accenture.application.mapper;

import com.franquicia.accenture.application.dto.response.TopProductoResponseDto;
import com.franquicia.accenture.domain.model.TopProductoModel;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-15T03:04:17-0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.4.jar, environment: Java 17.0.9 (Amazon.com Inc.)"
)
@Component
public class ITopProductoResponseMapperImpl implements ITopProductoResponseMapper {

    @Autowired
    private ISucursalResponseMapper iSucursalResponseMapper;
    @Autowired
    private IProductoResponseMapper iProductoResponseMapper;

    @Override
    public TopProductoResponseDto toResponseDto(TopProductoModel topProductoModel) {
        if ( topProductoModel == null ) {
            return null;
        }

        TopProductoResponseDto.TopProductoResponseDtoBuilder topProductoResponseDto = TopProductoResponseDto.builder();

        topProductoResponseDto.sucursal( iSucursalResponseMapper.toResponseDto( topProductoModel.getSucursal() ) );
        topProductoResponseDto.producto( iProductoResponseMapper.toResponseDto( topProductoModel.getProducto() ) );

        return topProductoResponseDto.build();
    }

    @Override
    public List<TopProductoResponseDto> toResponseDtoList(List<TopProductoModel> topProductoModels) {
        if ( topProductoModels == null ) {
            return null;
        }

        List<TopProductoResponseDto> list = new ArrayList<TopProductoResponseDto>( topProductoModels.size() );
        for ( TopProductoModel topProductoModel : topProductoModels ) {
            list.add( toResponseDto( topProductoModel ) );
        }

        return list;
    }
}
