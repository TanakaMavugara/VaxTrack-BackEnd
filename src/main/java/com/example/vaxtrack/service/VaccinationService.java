package com.example.vaxtrack.service;

import com.example.vaxtrack.model.Vaccination;
import com.example.vaxtrack.repository.VaccinationRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class VaccinationService {
    private final VaccinationRepository repository;

    public VaccinationService(VaccinationRepository repository) {
        this.repository = repository;
    }

    public Flux<Vaccination> getAllVaccinations() {
        return repository.findAll();
    }

    public Mono<Vaccination> saveVaccination(Vaccination vaccination) {
        return repository.save(vaccination);
    }
}
