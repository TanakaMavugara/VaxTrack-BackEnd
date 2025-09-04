package com.example.vaxtrack.model.booking;

import com.example.vaxtrack.model.child.ChildRepository;
import com.example.vaxtrack.model.clinic.ClinicRepository;
import com.example.vaxtrack.model.doctor.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class VaccineBookingService {

    private final VaccineBookingRepository repository;
    private final ChildRepository childRepository;
    private final ClinicRepository clinicRepository;
    private final DoctorRepository doctorRepository;

    // Add vaccine booking (doctor optional at this stage)
    public Mono<VaccineBookingResponse> addBooking(VaccineBookingDto dto, Long parentId) {
        // Validate child belongs to parent
        return childRepository.findById(dto.getChildId())
                .filter(child -> child.getParentId().equals(parentId))
                .switchIfEmpty(Mono.error(new RuntimeException("Child does not belong to logged-in parent")))
                .flatMap(child -> clinicRepository.findById(dto.getClinicId())
                        .switchIfEmpty(Mono.error(new RuntimeException("Clinic not found")))
                        .flatMap(clinic -> {
                            Mono<Long> doctorIdMono;

                            if (dto.getDoctorId() != null) {
                                // Validate doctor exists & belongs to same clinic
                                doctorIdMono = doctorRepository.findById(dto.getDoctorId())
                                        .filter(doc -> doc.getClinicId().equals(dto.getClinicId()))
                                        .map(doc -> doc.getId())
                                        .switchIfEmpty(Mono.error(new RuntimeException("Doctor not found in this clinic")));
                            } else {
                                doctorIdMono = Mono.justOrEmpty((Long) null);
                            }

                            return doctorIdMono.flatMap(doctorId -> {
                                VaccineBooking booking = new VaccineBooking();
                                booking.setChildId(dto.getChildId());
                                booking.setParentId(parentId);
                                booking.setClinicId(dto.getClinicId());
                                booking.setDoctorId(doctorId);
                                booking.setDate(dto.getDate());
                                booking.setVaccineType(dto.getVaccineType());
                                booking.setStatus(doctorId == null ? "PENDING" : "BOOKED");

                                return repository.save(booking)
                                        .map(saved -> new VaccineBookingResponse(
                                                "Vaccine booking successfully created",
                                                saved.getId(),
                                                saved.getChildId(),
                                                saved.getParentId(),
                                                saved.getClinicId(),
                                                saved.getDoctorId(),
                                                saved.getDate(),
                                                saved.getVaccineType()
                                        ));
                            });
                        })
                );
    }

    // Get all bookings for parent
    public Flux<VaccineBookingResponse> getBookingsByParent(Long parentId) {
        return repository.findByParentId(parentId)
                .map(booking -> new VaccineBookingResponse(
                        "Booking retrieved",
                        booking.getId(),
                        booking.getChildId(),
                        booking.getParentId(),
                        booking.getClinicId(),
                        booking.getDoctorId(),
                        booking.getDate(),
                        booking.getVaccineType()
                ));
    }

    // Get all bookings for a child
    public Flux<VaccineBookingResponse> getBookingsByChild(Long childId) {
        return repository.findByChildId(childId)
                .map(booking -> new VaccineBookingResponse(
                        "Booking retrieved",
                        booking.getId(),
                        booking.getChildId(),
                        booking.getParentId(),
                        booking.getClinicId(),
                        booking.getDoctorId(),
                        booking.getDate(),
                        booking.getVaccineType()
                ));
    }

    // Get bookings for doctor (clinic assigns later)
    public Flux<VaccineBooking> getBookingsForDoctor(Long doctorId) {
        return repository.findByDoctorId(doctorId);
    }

    // Assign doctor to existing booking (clinic-only action)
    public Mono<VaccineBookingResponse> assignDoctor(Long bookingId, Long doctorId) {
        return repository.findById(bookingId)
                .switchIfEmpty(Mono.error(new RuntimeException("Booking not found")))
                .flatMap(booking -> doctorRepository.findById(doctorId)
                        .switchIfEmpty(Mono.error(new RuntimeException("Doctor not found")))
                        .flatMap(doctor -> {
                            if (!doctor.getClinicId().equals(booking.getClinicId())) {
                                return Mono.error(new RuntimeException("Doctor does not belong to this clinic"));
                            }
                            booking.setDoctorId(doctorId);
                            booking.setStatus("ASSIGNED");
                            return repository.save(booking);
                        })
                )
                .map(saved -> new VaccineBookingResponse(
                        "Doctor successfully assigned",
                        saved.getId(),
                        saved.getChildId(),
                        saved.getParentId(),
                        saved.getClinicId(),
                        saved.getDoctorId(),
                        saved.getDate(),
                        saved.getVaccineType()
                ));
    }
}

