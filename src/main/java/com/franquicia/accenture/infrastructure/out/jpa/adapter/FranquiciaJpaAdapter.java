package com.franquicia.accenture.infrastructure.out.jpa.adapter;

import com.franquicia.accenture.domain.model.FranquiciaModel;
import com.franquicia.accenture.domain.spi.IFranquiciaPersistencePort;
import com.franquicia.accenture.infrastructure.out.jpa.mapper.IFranquiciaEntityMapper;
import com.franquicia.accenture.infrastructure.out.jpa.repository.IFranquiciaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class FranquiciaJpaAdapter implements IFranquiciaPersistencePort {

    private final IFranquiciaRepository franquiciaRepository;
    private final IFranquiciaEntityMapper franquiciaEntityMapper;

    @Override
    public Mono<FranquiciaModel> guardar(FranquiciaModel franquiciaModel) {
        return franquiciaRepository.save(franquiciaEntityMapper.toEntity(franquiciaModel))
                .map(saved -> {
                    franquiciaModel.setId(saved.getId());
                    return franquiciaModel;
                });
    }

    @Override
    public Mono<FranquiciaModel> buscarPorId(Long id) {
        return franquiciaRepository.findById(id)
                .map(franquiciaEntityMapper::toModel);
    }
}
