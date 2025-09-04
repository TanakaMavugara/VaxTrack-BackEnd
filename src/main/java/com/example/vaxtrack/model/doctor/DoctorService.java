package com.example.vaxtrack.model.doctor;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository repository;
    private final PasswordEncoder passwordEncoder;

    // Add doctor for a specific clinic
    public Mono<DoctorResponse> addDoctor(DoctorDto dto, Long clinicId) {
        Doctor doctor = new Doctor();
        doctor.setFirstName(dto.getFirstName());
        doctor.setLastName(dto.getLastName());
        doctor.setSpecialization(dto.getSpecialization());
        doctor.setEmail(dto.getEmail());
        doctor.setPhoneNumber(dto.getPhoneNumber());
        doctor.setClinicId(clinicId);
        doctor.setUsername(dto.getUsername());
        doctor.setPassword(passwordEncoder.encode(dto.getPassword())); // Or encode with PasswordEncoder


        return repository.save(doctor)
                .map(savedDoctor -> new DoctorResponse(
                        "Doctor successfully added",
                        savedDoctor.getId(),
                        savedDoctor.getFirstName(),
                        savedDoctor.getLastName(),
                        savedDoctor.getSpecialization(),
                        savedDoctor.getEmail(),
                        savedDoctor.getPhoneNumber(),
                        savedDoctor.getClinicId()
                ));
    }

    // Update doctor for a clinic
    public Mono<DoctorResponse> updateDoctor(Long id, DoctorDto dto, Long clinicId) {
        return repository.findById(id)
                .filter(doc -> doc.getClinicId() != null && doc.getClinicId().equals(clinicId))
                .flatMap(existing -> {
                    existing.setFirstName(dto.getFirstName());
                    existing.setLastName(dto.getLastName());
                    existing.setSpecialization(dto.getSpecialization());
                    existing.setEmail(dto.getEmail());
                    existing.setPhoneNumber(dto.getPhoneNumber());
                    return repository.save(existing);
                })
                .map(updated -> new DoctorResponse(
                        "Doctor successfully updated",
                        updated.getId(),
                        updated.getFirstName(),
                        updated.getLastName(),
                        updated.getSpecialization(),
                        updated.getEmail(),
                        updated.getPhoneNumber(),
                        updated.getClinicId()
                ));
    }

    // Delete doctor for a clinic
    public Mono<String> deleteDoctor(Long id, Long clinicId) {
        return repository.findById(id)
                .filter(doc -> doc.getClinicId() != null && doc.getClinicId().equals(clinicId))
                .flatMap(doc -> repository.delete(doc).then(Mono.just("Doctor successfully deleted")));
    }

    // Get a single doctor for a clinic
    public Mono<DoctorResponse> getDoctor(Long id, Long clinicId) {
        return repository.findById(id)
                .filter(doc -> doc.getClinicId() != null && doc.getClinicId().equals(clinicId))
                .map(doc -> new DoctorResponse(
                        "Doctor retrieved",
                        doc.getId(),
                        doc.getFirstName(),
                        doc.getLastName(),
                        doc.getSpecialization(),
                        doc.getEmail(),
                        doc.getPhoneNumber(),
                        doc.getClinicId()
                ));
    }

    // Get all doctors for a clinic
    public Flux<DoctorResponse> getAllDoctors(Long clinicId) {
        return repository.findAll()
                .filter(doc -> doc.getClinicId() != null && doc.getClinicId().equals(clinicId))
                .map(doc -> new DoctorResponse(
                        "Doctor retrieved",
                        doc.getId(),
                        doc.getFirstName(),
                        doc.getLastName(),
                        doc.getSpecialization(),
                        doc.getEmail(),
                        doc.getPhoneNumber(),
                        doc.getClinicId()
                ));
    }
    // In DoctorService
    public Mono<Doctor> findByUsername(String username) {
        return repository.findByUsername(username);
    }

}
