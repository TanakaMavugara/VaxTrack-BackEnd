package com.example.vaxtrack.controller;

import com.example.vaxtrack.model.assignment.AssignDoctorRequest;
import com.example.vaxtrack.model.booking.VaccineBookingRepository;
import com.example.vaxtrack.model.doctor.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/clinic/bookings")
@RequiredArgsConstructor
public class ClinicBookingController {

    private final VaccineBookingRepository bookingRepository;
    private final DoctorRepository doctorRepository;

    @PutMapping("/assign-doctor")
    public Mono<ResponseEntity<String>> assignDoctorToBooking(@RequestBody AssignDoctorRequest request) {
        return bookingRepository.findById(request.getBookingId())
                .flatMap(booking -> {
                    // check doctor exists
                    return doctorRepository.findById(request.getDoctorId())
                            .flatMap(doctor -> {
                                // ensure doctor belongs to the same clinic as booking
                                if (!doctor.getClinicId().equals(booking.getClinicId())) {
                                    return Mono.just(ResponseEntity.badRequest()
                                            .body("Doctor does not belong to this clinic"));
                                }

                                booking.setDoctorId(doctor.getId());
                                booking.setStatus("ASSIGNED");

                                return bookingRepository.save(booking)
                                        .thenReturn(ResponseEntity.ok("Doctor assigned successfully"));
                            });
                })
                .switchIfEmpty(Mono.just(ResponseEntity.badRequest().body("Booking not found")));
    }
}
