package com.example.vaxtrack.model.vaccine;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class VaccineService {

    private final VaccineRepository repository;

    public Mono<Vaccine> addVaccine(VaccineDto dto) {
        Vaccine vaccine = new Vaccine();
        vaccine.setName(dto.getName());
        vaccine.setDescription(dto.getDescription());
        vaccine.setClinicId(dto.getClinicId());
        vaccine.setDoctorId(dto.getDoctorId());
        return repository.save(vaccine);
    }

    public Mono<Vaccine> updateVaccine(Long id, VaccineDto dto) {
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setName(dto.getName());
                    existing.setDescription(dto.getDescription());
                    existing.setClinicId(dto.getClinicId());
                    existing.setDoctorId(dto.getDoctorId());
                    return repository.save(existing);
                });
    }

    public Mono<Void> deleteVaccine(Long id) {
        return repository.deleteById(id);
    }

    public Mono<Vaccine> getVaccine(Long id) {
        return repository.findById(id);
    }

    public Flux<Vaccine> getAllVaccines() {
        return repository.findAll();
    }

    public Flux<Vaccine> getVaccinesByClinic(Long clinicId) {
        return repository.findAll()
                .filter(v -> v.getClinicId() != null && v.getClinicId().equals(clinicId));
    }

    public Flux<Vaccine> getVaccinesByDoctor(Long doctorId) {
        return repository.findAll()
                .filter(v -> v.getDoctorId() != null && v.getDoctorId().equals(doctorId));
    }
}
