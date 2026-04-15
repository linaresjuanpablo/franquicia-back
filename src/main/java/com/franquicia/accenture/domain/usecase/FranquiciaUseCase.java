package com.franquicia.accenture.domain.usecase;

import com.franquicia.accenture.domain.api.IFranquiciaServicePort;
import com.franquicia.accenture.domain.exception.FranquiciaNoEncontradaException;
import com.franquicia.accenture.domain.model.FranquiciaModel;
import com.franquicia.accenture.domain.model.TopProductoModel;
import com.franquicia.accenture.domain.spi.IFranquiciaPersistencePort;
import com.franquicia.accenture.domain.spi.IProductoPersistencePort;
import com.franquicia.accenture.domain.spi.ISucursalPersistencePort;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class FranquiciaUseCase implements IFranquiciaServicePort {

    private final IFranquiciaPersistencePort franquiciaPersistencePort;
    private final ISucursalPersistencePort sucursalPersistencePort;
    private final IProductoPersistencePort productoPersistencePort;

    public FranquiciaUseCase(IFranquiciaPersistencePort franquiciaPersistencePort,
                             ISucursalPersistencePort sucursalPersistencePort,
                             IProductoPersistencePort productoPersistencePort) {
        this.franquiciaPersistencePort = franquiciaPersistencePort;
        this.sucursalPersistencePort = sucursalPersistencePort;
        this.productoPersistencePort = productoPersistencePort;
    }

    @Override
    public Mono<FranquiciaModel> agregarFranquicia(FranquiciaModel franquiciaModel) {
        return franquiciaPersistencePort.guardar(franquiciaModel);
    }

    @Override
    public Mono<Void> actualizarNombreFranquicia(Long id, String nuevoNombre) {
        return franquiciaPersistencePort.buscarPorId(id)
                .switchIfEmpty(Mono.error(new FranquiciaNoEncontradaException(id)))
                .flatMap(franquicia -> {
                    franquicia.setNombre(nuevoNombre);
                    return franquiciaPersistencePort.guardar(franquicia);
                })
                .then();
    }

    @Override
    public Flux<TopProductoModel> obtenerTopProductosPorSucursal(Long franquiciaId) {
        return franquiciaPersistencePort.buscarPorId(franquiciaId)
                .switchIfEmpty(Mono.error(new FranquiciaNoEncontradaException(franquiciaId)))
                .flatMapMany(f -> sucursalPersistencePort.buscarPorFranquiciaId(franquiciaId))
                .flatMap(sucursal -> productoPersistencePort.buscarTopPorSucursalId(sucursal.getId())
                        .map(producto -> TopProductoModel.builder()
                                .sucursal(sucursal)
                                .producto(producto)
                                .build())
                );
    }
}
