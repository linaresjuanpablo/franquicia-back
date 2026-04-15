package com.franquicia.accenture.infrastructure.out.jpa.mapper;

import com.franquicia.accenture.domain.model.FranquiciaModel;
import com.franquicia.accenture.infrastructure.out.jpa.entity.FranquiciaEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-15T03:04:16-0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.4.jar, environment: Java 17.0.9 (Amazon.com Inc.)"
)
@Component
public class IFranquiciaEntityMapperImpl implements IFranquiciaEntityMapper {

    @Override
    public FranquiciaEntity toEntity(FranquiciaModel franquiciaModel) {
        if ( franquiciaModel == null ) {
            return null;
        }

        FranquiciaEntity.FranquiciaEntityBuilder franquiciaEntity = FranquiciaEntity.builder();

        franquiciaEntity.id( franquiciaModel.getId() );
        franquiciaEntity.nombre( franquiciaModel.getNombre() );

        return franquiciaEntity.build();
    }

    @Override
    public FranquiciaModel toModel(FranquiciaEntity franquiciaEntity) {
        if ( franquiciaEntity == null ) {
            return null;
        }

        FranquiciaModel.FranquiciaModelBuilder franquiciaModel = FranquiciaModel.builder();

        franquiciaModel.id( franquiciaEntity.getId() );
        franquiciaModel.nombre( franquiciaEntity.getNombre() );

        return franquiciaModel.build();
    }
}
