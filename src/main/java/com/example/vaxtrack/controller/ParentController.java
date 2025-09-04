package com.example.vaxtrack.controller;


import com.example.vaxtrack.model.parent.Parent;
import com.example.vaxtrack.model.parent.ParentDto;
import com.example.vaxtrack.model.parent.ParentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/parents")
@RequiredArgsConstructor
public class ParentController {

    private final ParentService service;

    @PostMapping("/register")
    public Mono<Parent> registerParent(@Valid @RequestBody ParentDto dto) {
        return service.addParent(dto); // service should hash password here
    }


    @PostMapping
    public Mono<Parent> addParent(@RequestBody ParentDto dto) {
        return service.addParent(dto);
    }

    @PutMapping("/{id}")
    public Mono<Parent> updateParent(@PathVariable Long id, @RequestBody ParentDto dto) {
        return service.updateParent(id, dto);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> deleteParent(@PathVariable Long id) {
        return service.deleteParent(id);
    }

    @GetMapping("/{id}")
    public Mono<Parent> getParent(@PathVariable Long id) {
        return service.getParent(id);
    }

    @GetMapping
    public Flux<Parent> getAllParents() {
        return service.getAllParents();
    }
}
