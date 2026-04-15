package com.franquicia.accenture.application.mapper;

import com.franquicia.accenture.application.dto.response.FranquiciaResponseDto;
import com.franquicia.accenture.application.dto.response.SucursalResponseDto;
import com.franquicia.accenture.domain.model.FranquiciaModel;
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
public class IFranquiciaResponseMapperImpl implements IFranquiciaResponseMapper {

    @Autowired
    private ISucursalResponseMapper iSucursalResponseMapper;

    @Override
    public FranquiciaResponseDto toResponseDto(FranquiciaModel franquiciaModel) {
        if ( franquiciaModel == null ) {
            return null;
        }

        FranquiciaResponseDto.FranquiciaResponseDtoBuilder franquiciaResponseDto = FranquiciaResponseDto.builder();

        franquiciaResponseDto.id( franquiciaModel.getId() );
        franquiciaResponseDto.nombre( franquiciaModel.getNombre() );
        franquiciaResponseDto.sucursales( sucursalModelListToSucursalResponseDtoList( franquiciaModel.getSucursales() ) );

        return franquiciaResponseDto.build();
    }

    protected List<SucursalResponseDto> sucursalModelListToSucursalResponseDtoList(List<SucursalModel> list) {
        if ( list == null ) {
            return null;
        }

        List<SucursalResponseDto> list1 = new ArrayList<SucursalResponseDto>( list.size() );
        for ( SucursalModel sucursalModel : list ) {
            list1.add( iSucursalResponseMapper.toResponseDto( sucursalModel ) );
        }

        return list1;
    }
}
