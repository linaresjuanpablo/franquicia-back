package com.franquicia.accenture.infrastructure.out.jpa.adapter;

import com.franquicia.accenture.domain.model.ProductoModel;
import com.franquicia.accenture.domain.spi.IProductoPersistencePort;
import com.franquicia.accenture.infrastructure.out.jpa.mapper.IProductoEntityMapper;
import com.franquicia.accenture.infrastructure.out.jpa.repository.IProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class ProductoJpaAdapter implements IProductoPersistencePort {

    private final IProductoRepository productoRepository;
    private final IProductoEntityMapper productoEntityMapper;

    @Override
    public Mono<ProductoModel> guardar(ProductoModel productoModel) {
        return productoRepository.save(productoEntityMapper.toEntity(productoModel))
                .map(saved -> {
                    productoModel.setId(saved.getId());
                    return productoModel;
                });
    }

    @Override
    public Mono<ProductoModel> buscarPorId(Long id) {
        return productoRepository.findById(id)
                .map(productoEntityMapper::toModel);
    }

    @Override
    public Mono<Void> eliminar(Long id) {
        return productoRepository.deleteById(id);
    }

    @Override
    public Mono<ProductoModel> buscarTopPorSucursalId(Long sucursalId) {
        return productoRepository.findFirstBySucursalIdOrderByStockDesc(sucursalId)
                .map(productoEntityMapper::toModel);
    }
}
