package com.franquicia.accenture.infrastructure.out.jpa.adapter;

import com.franquicia.accenture.domain.model.SucursalModel;
import com.franquicia.accenture.domain.spi.ISucursalPersistencePort;
import com.franquicia.accenture.infrastructure.out.jpa.mapper.ISucursalEntityMapper;
import com.franquicia.accenture.infrastructure.out.jpa.repository.ISucursalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class SucursalJpaAdapter implements ISucursalPersistencePort {

    private final ISucursalRepository sucursalRepository;
    private final ISucursalEntityMapper sucursalEntityMapper;

    @Override
    public Mono<SucursalModel> guardar(SucursalModel sucursalModel) {
        return sucursalRepository.save(sucursalEntityMapper.toEntity(sucursalModel))
                .map(saved -> {
                    sucursalModel.setId(saved.getId());
                    return sucursalModel;
                });
    }

    @Override
    public Mono<SucursalModel> buscarPorId(Long id) {
        return sucursalRepository.findById(id)
                .map(sucursalEntityMapper::toModel);
    }

    @Override
    public Flux<SucursalModel> buscarPorFranquiciaId(Long franquiciaId) {
        return sucursalRepository.findByFranquiciaId(franquiciaId)
                .map(sucursalEntityMapper::toModel);
    }
}
