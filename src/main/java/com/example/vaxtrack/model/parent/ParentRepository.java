package com.example.vaxtrack.model.parent;


import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface ParentRepository extends ReactiveCrudRepository<Parent, Long> {
    Mono<Parent> findByUsername(String username);

}
