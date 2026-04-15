package com.franquicia.accenture.application.mapper;

import com.franquicia.accenture.application.dto.request.SucursalRequestDto;
import com.franquicia.accenture.domain.model.SucursalModel;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-15T03:04:16-0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.4.jar, environment: Java 17.0.9 (Amazon.com Inc.)"
)
@Component
public class ISucursalRequestMapperImpl implements ISucursalRequestMapper {

    @Override
    public SucursalModel toModel(SucursalRequestDto sucursalRequestDto) {
        if ( sucursalRequestDto == null ) {
            return null;
        }

        SucursalModel.SucursalModelBuilder sucursalModel = SucursalModel.builder();

        sucursalModel.nombre( sucursalRequestDto.getNombre() );

        return sucursalModel.build();
    }
}
