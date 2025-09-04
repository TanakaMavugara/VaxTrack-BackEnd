package com.example.vaxtrack.model.clinic;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface ClinicRepository extends ReactiveCrudRepository<Clinic, Long> {
    Mono<Clinic> findByUsername(String username);
}
