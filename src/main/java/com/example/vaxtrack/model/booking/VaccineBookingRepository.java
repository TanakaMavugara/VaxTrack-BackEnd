package com.example.vaxtrack.model.booking;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface VaccineBookingRepository extends ReactiveCrudRepository<VaccineBooking, Long> {
    Flux<VaccineBooking> findByParentId(Long parentId);
    Flux<VaccineBooking> findByChildId(Long childId);
    Flux<VaccineBooking> findByDoctorId(Long doctorId);
}
