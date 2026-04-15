package com.franquicia.accenture.infrastructure.configuration;

import com.franquicia.accenture.domain.api.IFranquiciaServicePort;
import com.franquicia.accenture.domain.api.IProductoServicePort;
import com.franquicia.accenture.domain.api.ISucursalServicePort;
import com.franquicia.accenture.domain.spi.IFranquiciaPersistencePort;
import com.franquicia.accenture.domain.spi.IProductoPersistencePort;
import com.franquicia.accenture.domain.spi.ISucursalPersistencePort;
import com.franquicia.accenture.domain.usecase.FranquiciaUseCase;
import com.franquicia.accenture.domain.usecase.ProductoUseCase;
import com.franquicia.accenture.domain.usecase.SucursalUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {

    private final IFranquiciaPersistencePort franquiciaPersistencePort;
    private final ISucursalPersistencePort sucursalPersistencePort;
    private final IProductoPersistencePort productoPersistencePort;

    @Bean
    public IFranquiciaServicePort franquiciaServicePort() {
        return new FranquiciaUseCase(franquiciaPersistencePort, sucursalPersistencePort, productoPersistencePort);
    }

    @Bean
    public ISucursalServicePort sucursalServicePort() {
        return new SucursalUseCase(franquiciaPersistencePort, sucursalPersistencePort);
    }

    @Bean
    public IProductoServicePort productoServicePort() {
        return new ProductoUseCase(sucursalPersistencePort, productoPersistencePort);
    }
}
