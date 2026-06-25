package org.formation.projet5.dao;

import org.formation.projet5.models.ClientDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface ClientR2dbcDao extends ReactiveCrudRepository<ClientDto, Integer> {

    @Query("""
        SELECT *
        FROM client
        WHERE LOWER(name)
        LIKE LOWER(CONCAT('%', :name, '%'))
        """)
    Flux<ClientDto> findByNameLike(String name);

    @Query("""
        SELECT *
        FROM client
        WHERE email
        LIKE CONCAT('%', :email, '%')
        """)
    Flux<ClientDto> findByEmailLike(String email);

    // Pagination

    @Query("""
    SELECT *
    FROM client
    ORDER BY id
    LIMIT :size
    OFFSET :offset
    """)
    Flux<ClientDto> findPage(int size, long offset);

}
