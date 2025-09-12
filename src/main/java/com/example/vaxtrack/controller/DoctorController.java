package com.example.vaxtrack.controller;

import com.example.vaxtrack.model.booking.VaccineBooking;
import com.example.vaxtrack.model.booking.VaccineBookingService;
import com.example.vaxtrack.model.clinic.ClinicRepository;
import com.example.vaxtrack.model.doctor.DoctorDto;
import com.example.vaxtrack.model.doctor.DoctorResponse;
import com.example.vaxtrack.model.doctor.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService service;
    private final ClinicRepository clinicRepository;
    private final VaccineBookingService vaccineBookingService;

    // Add doctor (clinic-scoped)
    @PostMapping
    public Mono<DoctorResponse> addDoctor(@RequestBody DoctorDto dto) {
        return ReactiveSecurityContextHolder.getContext()
                .map(ctx -> ctx.getAuthentication().getName())
                .flatMap(username -> clinicRepository.findByUsername(username))
                .flatMap(clinic -> service.addDoctor(dto, clinic.getId()));
    }

    // Update doctor (clinic-scoped)
    @PutMapping("/{id}")
    public Mono<DoctorResponse> updateDoctor(@PathVariable Long id,
                                             @RequestBody DoctorDto dto) {
        return ReactiveSecurityContextHolder.getContext()
                .map(ctx -> ctx.getAuthentication().getName())
                .flatMap(username -> clinicRepository.findByUsername(username))
                .flatMap(clinic -> service.updateDoctor(id, dto, clinic.getId()));
    }

    // Delete doctor (clinic-scoped)
    @DeleteMapping("/{id}")
    public Mono<String> deleteDoctor(@PathVariable Long id) {
        return ReactiveSecurityContextHolder.getContext()
                .map(ctx -> ctx.getAuthentication().getName())
                .flatMap(username -> clinicRepository.findByUsername(username))
                .flatMap(clinic -> service.deleteDoctor(id, clinic.getId()));
    }

    // Get a single doctor (clinic-scoped)
    @GetMapping("/{id}")
    public Mono<DoctorResponse> getDoctor(@PathVariable String id) {
        // Remove trailing 'L' or 'l' if present
        if (id.endsWith("L") || id.endsWith("l")) {
            id = id.substring(0, id.length() - 1);
        }

        Long doctorId;
        try {
            doctorId = Long.parseLong(id);
        } catch (NumberFormatException e) {
            return Mono.error(new IllegalArgumentException("Invalid doctor ID: " + id));
        }

        return ReactiveSecurityContextHolder.getContext()
                .map(ctx -> ctx.getAuthentication().getName())
                .flatMap(username -> clinicRepository.findByUsername(username))
                .flatMap(clinic -> service.getDoctor(doctorId, clinic.getId()));
    }


    // Get all doctors (clinic-scoped)
    @GetMapping
    public Flux<DoctorResponse> getAllDoctors() {
        return ReactiveSecurityContextHolder.getContext()
                .map(ctx -> ctx.getAuthentication().getName())
                .flatMap(username -> clinicRepository.findByUsername(username))
                .flatMapMany(clinic -> service.getAllDoctors(clinic.getId()));
    }
    @GetMapping("/bookings")
    public Flux<VaccineBooking> getMyBookings() {
        return ReactiveSecurityContextHolder.getContext()
                .map(ctx -> ctx.getAuthentication().getName())
                .flatMapMany(username -> service.findByUsername(username) // doctor lookup
                        .flatMapMany(doc -> vaccineBookingService.getBookingsForDoctor(doc.getId())));
    }

}
