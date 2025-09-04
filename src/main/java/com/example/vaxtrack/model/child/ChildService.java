package com.example.vaxtrack.model.child;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ChildService {

    private final ChildRepository repository;

    // Add child
    public Mono<ChildResponse> addChild(ChildDto dto, Long parentId) {
        Child child = new Child();
        child.setFirstName(dto.getFirstName());
        child.setLastName(dto.getLastName());
        child.setDateOfBirth(dto.getDateOfBirth());
        child.setGender(dto.getGender());
        child.setParentId(parentId);

        return repository.save(child)
                .map(savedChild -> new ChildResponse(
                        "Child successfully added",
                        savedChild.getId(),
                        savedChild.getFirstName(),
                        savedChild.getLastName(),
                        savedChild.getDateOfBirth(),
                        savedChild.getGender(),
                        savedChild.getParentId()
                ));
    }

    // Update child
    public Mono<ChildResponse> updateChild(Long id, ChildDto dto, Long parentId) {
        return repository.findById(id)
                .filter(child -> child.getParentId() != null && child.getParentId().equals(parentId))
                .flatMap(existing -> {
                    existing.setFirstName(dto.getFirstName());
                    existing.setLastName(dto.getLastName());
                    existing.setDateOfBirth(dto.getDateOfBirth());
                    existing.setGender(dto.getGender());
                    return repository.save(existing);
                })
                .map(updatedChild -> new ChildResponse(
                        "Child successfully updated",
                        updatedChild.getId(),
                        updatedChild.getFirstName(),
                        updatedChild.getLastName(),
                        updatedChild.getDateOfBirth(),
                        updatedChild.getGender(),
                        updatedChild.getParentId()
                ));
    }

    // Delete child
    public Mono<String> deleteChild(Long id, Long parentId) {
        return repository.findById(id)
                .filter(child -> child.getParentId() != null && child.getParentId().equals(parentId))
                .flatMap(child -> repository.delete(child).then(Mono.just("Child successfully deleted")));
    }

    // Get a single child
    public Mono<ChildResponse> getChild(Long id, Long parentId) {
        return repository.findById(id)
                .filter(child -> child.getParentId() != null && child.getParentId().equals(parentId))
                .map(child -> new ChildResponse(
                        "Child retrieved",
                        child.getId(),
                        child.getFirstName(),
                        child.getLastName(),
                        child.getDateOfBirth(),
                        child.getGender(),
                        child.getParentId()
                ));
    }

    // Get all children
    public Flux<ChildResponse> getAllChildren(Long parentId) {
        return repository.findAll()
                .filter(child -> child.getParentId() != null && child.getParentId().equals(parentId))
                .map(child -> new ChildResponse(
                        "Child retrieved",
                        child.getId(),
                        child.getFirstName(),
                        child.getLastName(),
                        child.getDateOfBirth(),
                        child.getGender(),
                        child.getParentId()
                ));
    }
}
