package com.example.vaxtrack.model.vaccine;


import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VaccineRepository extends ReactiveCrudRepository<Vaccine, Long> {
}
