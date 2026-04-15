package com.franquicia.accenture.infrastructure.out.jpa.mapper;

import com.franquicia.accenture.domain.model.SucursalModel;
import com.franquicia.accenture.infrastructure.out.jpa.entity.SucursalEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-15T03:04:16-0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.4.jar, environment: Java 17.0.9 (Amazon.com Inc.)"
)
@Component
public class ISucursalEntityMapperImpl implements ISucursalEntityMapper {

    @Override
    public SucursalEntity toEntity(SucursalModel sucursalModel) {
        if ( sucursalModel == null ) {
            return null;
        }

        SucursalEntity.SucursalEntityBuilder sucursalEntity = SucursalEntity.builder();

        sucursalEntity.id( sucursalModel.getId() );
        sucursalEntity.nombre( sucursalModel.getNombre() );
        sucursalEntity.franquiciaId( sucursalModel.getFranquiciaId() );

        return sucursalEntity.build();
    }

    @Override
    public SucursalModel toModel(SucursalEntity sucursalEntity) {
        if ( sucursalEntity == null ) {
            return null;
        }

        SucursalModel.SucursalModelBuilder sucursalModel = SucursalModel.builder();

        sucursalModel.id( sucursalEntity.getId() );
        sucursalModel.nombre( sucursalEntity.getNombre() );
        sucursalModel.franquiciaId( sucursalEntity.getFranquiciaId() );

        return sucursalModel.build();
    }
}
