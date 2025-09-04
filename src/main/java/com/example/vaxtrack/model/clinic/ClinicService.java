package com.example.vaxtrack.model.clinic;


import com.example.vaxtrack.model.doctor.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClinicService {

    private final ClinicRepository clinicRepository;
    private final DoctorRepository doctorRepository;

    public Mono<Clinic> addClinic(ClinicDto dto) {
        Clinic clinic = new Clinic();
        clinic.setName(dto.getName());
        clinic.setAddress(dto.getAddress());
        clinic.setPhoneNumber(dto.getPhoneNumber());

        return clinicRepository.save(clinic)
                .flatMap(savedClinic -> {
                    // Link doctors to this clinic
                    List<Long> doctorIds = dto.getDoctorIds();
                    if (doctorIds != null && !doctorIds.isEmpty()) {
                        return Flux.fromIterable(doctorIds)
                                .flatMap(id -> doctorRepository.findById(id)
                                        .flatMap(doctor -> {
                                            doctor.setClinicId(savedClinic.getId()); // assuming hospitalId links doctor to clinic
                                            return doctorRepository.save(doctor);
                                        }))
                                .then(Mono.just(savedClinic));
                    }
                    return Mono.just(savedClinic);
                });
    }

    public Mono<Clinic> updateClinic(Long id, ClinicDto dto) {
        return clinicRepository.findById(id)
                .flatMap(existing -> {
                    existing.setName(dto.getName());
                    existing.setAddress(dto.getAddress());
                    existing.setPhoneNumber(dto.getPhoneNumber());
                    return clinicRepository.save(existing)
                            .flatMap(updated -> {
                                List<Long> doctorIds = dto.getDoctorIds();
                                if (doctorIds != null) {
                                    return Flux.fromIterable(doctorIds)
                                            .flatMap(doctorId -> doctorRepository.findById(doctorId)
                                                    .flatMap(doctor -> {
                                                        doctor.setClinicId(updated.getId());
                                                        return doctorRepository.save(doctor);
                                                    }))
                                            .then(Mono.just(updated));
                                }
                                return Mono.just(updated);
                            });
                });
    }

    public Mono<Void> deleteClinic(Long id) {
        // Optionally unlink doctors first
        return doctorRepository.findAll()
                .filter(doctor -> doctor.getClinicId() != null && doctor.getClinicId().equals(id))
                .flatMap(doctor -> {
                    doctor.setClinicId(null);
                    return doctorRepository.save(doctor);
                })
                .then(clinicRepository.deleteById(id));
    }

    public Mono<Clinic> getClinic(Long id) {
        return clinicRepository.findById(id);
    }

    public Flux<Clinic> getAllClinics() {
        return clinicRepository.findAll();
    }
}
