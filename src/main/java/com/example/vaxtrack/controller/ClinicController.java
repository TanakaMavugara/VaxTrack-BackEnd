package com.example.vaxtrack.controller;


import com.example.vaxtrack.model.clinic.Clinic;
import com.example.vaxtrack.model.clinic.ClinicDto;
import com.example.vaxtrack.model.clinic.ClinicService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/clinics")
@RequiredArgsConstructor
public class ClinicController {

    private final ClinicService service;

    @PostMapping
    public Mono<Clinic> addClinic(@RequestBody ClinicDto dto) {
        return service.addClinic(dto);
    }

    @PutMapping("/{id}")
    public Mono<Clinic> updateClinic(@PathVariable Long id, @RequestBody ClinicDto dto) {
        return service.updateClinic(id, dto);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> deleteClinic(@PathVariable Long id) {
        return service.deleteClinic(id);
    }

    @GetMapping("/{id}")
    public Mono<Clinic> getClinic(@PathVariable Long id) {
        return service.getClinic(id);
    }

    @GetMapping
    public Flux<Clinic> getAllClinics() {
        return service.getAllClinics();
    }
}
