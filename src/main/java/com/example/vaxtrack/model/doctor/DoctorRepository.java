package com.example.vaxtrack.model.doctor;


import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface DoctorRepository extends ReactiveCrudRepository<Doctor, Long> {
    Mono<Doctor> findByUsername(String username);
}
