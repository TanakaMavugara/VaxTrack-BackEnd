package com.example.vaxtrack.controller;

import com.example.vaxtrack.model.booking.VaccineBookingDto;
import com.example.vaxtrack.model.booking.VaccineBookingResponse;
import com.example.vaxtrack.model.booking.VaccineBookingService;
import com.example.vaxtrack.model.parent.ParentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class VaccineBookingController {

    private final VaccineBookingService service;
    private final ParentRepository parentRepository;

    // Create a vaccine booking for a child (parent logged in)
    @PostMapping
    public Mono<VaccineBookingResponse> addBooking(@RequestBody VaccineBookingDto dto) {
        return ReactiveSecurityContextHolder.getContext()
                .map(ctx -> ctx.getAuthentication().getName())
                .flatMap(username -> parentRepository.findByUsername(username))
                .flatMap(parent -> service.addBooking(dto, parent.getId()));
    }

    // Get all bookings for logged-in parent
    @GetMapping
    public Flux<VaccineBookingResponse> getBookings() {
        return ReactiveSecurityContextHolder.getContext()
                .map(ctx -> ctx.getAuthentication().getName())
                .flatMap(username -> parentRepository.findByUsername(username))
                .flatMapMany(parent -> service.getBookingsByParent(parent.getId()));
    }

}
