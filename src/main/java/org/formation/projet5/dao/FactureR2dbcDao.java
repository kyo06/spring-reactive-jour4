package org.formation.projet5.dao;

import org.formation.projet5.models.FactureDto;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface FactureR2dbcDao extends ReactiveCrudRepository<FactureDto, Integer> {

    Flux<FactureDto> findByIdClient(Integer idClient);
}