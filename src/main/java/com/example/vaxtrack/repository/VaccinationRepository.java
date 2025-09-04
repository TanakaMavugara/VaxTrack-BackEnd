package com.example.vaxtrack.repository;

import com.example.vaxtrack.model.Vaccination;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VaccinationRepository extends ReactiveCrudRepository<Vaccination, Long> {
}
