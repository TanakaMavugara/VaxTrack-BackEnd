package com.example.vaxtrack.controller;

import com.example.vaxtrack.model.Vaccination;
import com.example.vaxtrack.service.VaccinationService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/vaccinations")
public class VaccinationController {
    private final VaccinationService service;

    public VaccinationController(VaccinationService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Vaccination> getAll() {
        return service.getAllVaccinations();
    }

    @PostMapping
    public Mono<Vaccination> create(@RequestBody Vaccination vaccination) {
        return service.saveVaccination(vaccination);
    }
}
