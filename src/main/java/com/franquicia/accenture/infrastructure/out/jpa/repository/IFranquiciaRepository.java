package com.franquicia.accenture.infrastructure.out.jpa.repository;

import com.franquicia.accenture.infrastructure.out.jpa.entity.FranquiciaEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface IFranquiciaRepository extends ReactiveCrudRepository<FranquiciaEntity, Long> {
}
