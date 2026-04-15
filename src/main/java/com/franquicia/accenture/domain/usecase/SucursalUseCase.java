package com.franquicia.accenture.domain.usecase;

import com.franquicia.accenture.domain.api.ISucursalServicePort;
import com.franquicia.accenture.domain.exception.FranquiciaNoEncontradaException;
import com.franquicia.accenture.domain.exception.SucursalNoEncontradaException;
import com.franquicia.accenture.domain.model.SucursalModel;
import com.franquicia.accenture.domain.spi.IFranquiciaPersistencePort;
import com.franquicia.accenture.domain.spi.ISucursalPersistencePort;
import reactor.core.publisher.Mono;

public class SucursalUseCase implements ISucursalServicePort {

    private final IFranquiciaPersistencePort franquiciaPersistencePort;
    private final ISucursalPersistencePort sucursalPersistencePort;

    public SucursalUseCase(IFranquiciaPersistencePort franquiciaPersistencePort,
                           ISucursalPersistencePort sucursalPersistencePort) {
        this.franquiciaPersistencePort = franquiciaPersistencePort;
        this.sucursalPersistencePort = sucursalPersistencePort;
    }

    @Override
    public Mono<SucursalModel> agregarSucursal(Long franquiciaId, SucursalModel sucursalModel) {
        return franquiciaPersistencePort.buscarPorId(franquiciaId)
                .switchIfEmpty(Mono.error(new FranquiciaNoEncontradaException(franquiciaId)))
                .flatMap(f -> {
                    sucursalModel.setFranquiciaId(franquiciaId);
                    return sucursalPersistencePort.guardar(sucursalModel);
                });
    }

    @Override
    public Mono<Void> actualizarNombreSucursal(Long id, String nuevoNombre) {
        return sucursalPersistencePort.buscarPorId(id)
                .switchIfEmpty(Mono.error(new SucursalNoEncontradaException(id)))
                .flatMap(sucursal -> {
                    sucursal.setNombre(nuevoNombre);
                    return sucursalPersistencePort.guardar(sucursal);
                })
                .then();
    }
}
