package org.formation.projet5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring MVC avec JPA  | WebFlux / R2DBC
 * ResponseEntity<T>	| Mono<ResponseEntity<T>>
 * List<T>	            | Flux<T>
 * Optional<T>	        | Mono<T>
 * CrudRepository	    | ReactiveCrudRepository
 * @Entity    @Table    | @Table
 * @OneToMany           | chargement manuel
 * Page<T>              | Flux<T> + LIMIT/OFFSET
 * JpaRepository	    | ReactiveCrudRepository / R2dbcEntityTemplate
 *
 *
 *
 *
 * */



@SpringBootApplication
public class Projet5Application {

    public static void main(String[] args) {
        SpringApplication.run(Projet5Application.class, args);
    }

}
