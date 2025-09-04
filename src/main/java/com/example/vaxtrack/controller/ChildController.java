package com.example.vaxtrack.controller;

import com.example.vaxtrack.model.child.ChildDto;
import com.example.vaxtrack.model.child.ChildResponse;
import com.example.vaxtrack.model.child.ChildService;
import com.example.vaxtrack.model.parent.ParentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/children")
@RequiredArgsConstructor
public class ChildController {

    private final ChildService service;
    private final ParentRepository parentRepository;

    // Add child
    @PostMapping
    public Mono<ChildResponse> addChild(@RequestBody ChildDto dto) {
        return ReactiveSecurityContextHolder.getContext()
                .map(ctx -> ctx.getAuthentication().getName())
                .flatMap(username -> parentRepository.findByUsername(username))
                .flatMap(parent -> service.addChild(dto, parent.getId()));
    }

    // Update child
    @PutMapping("/{id}")
    public Mono<ChildResponse> updateChild(@PathVariable Long id,
                                           @RequestBody ChildDto dto) {
        return ReactiveSecurityContextHolder.getContext()
                .map(ctx -> ctx.getAuthentication().getName())
                .flatMap(username -> parentRepository.findByUsername(username))
                .flatMap(parent -> service.updateChild(id, dto, parent.getId()));
    }

    // Delete child
    @DeleteMapping("/{id}")
    public Mono<String> deleteChild(@PathVariable Long id) {
        return ReactiveSecurityContextHolder.getContext()
                .map(ctx -> ctx.getAuthentication().getName())
                .flatMap(username -> parentRepository.findByUsername(username))
                .flatMap(parent -> service.deleteChild(id, parent.getId()));
    }

    // Get a single child
    @GetMapping("/{id}")
    public Mono<ChildResponse> getChild(@PathVariable Long id) {
        return ReactiveSecurityContextHolder.getContext()
                .map(ctx -> ctx.getAuthentication().getName())
                .flatMap(username -> parentRepository.findByUsername(username))
                .flatMap(parent -> service.getChild(id, parent.getId()));
    }

    // Get all children for logged-in parent
    @GetMapping
    public Flux<ChildResponse> getAllChildren() {
        return ReactiveSecurityContextHolder.getContext()
                .map(ctx -> ctx.getAuthentication().getName())
                .flatMap(username -> parentRepository.findByUsername(username))
                .flatMapMany(parent -> service.getAllChildren(parent.getId()));
    }
}
