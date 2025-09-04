package com.example.vaxtrack.model.parent;

import com.example.vaxtrack.model.child.ChildRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParentService {

    private final ParentRepository parentRepository;
    private final ChildRepository childRepository;
    private final PasswordEncoder passwordEncoder;

    // -------------------------------
    // Add parent with username/password
    // -------------------------------
    public Mono<Parent> addParent(ParentDto dto) {
        Parent parent = new Parent();
        parent.setFirstName(dto.getFirstName());
        parent.setLastName(dto.getLastName());
        parent.setEmail(dto.getEmail());
        parent.setPhoneNumber(dto.getPhoneNumber());
        parent.setUsername(dto.getUsername()); // ✅ must include
        parent.setPassword(passwordEncoder.encode(dto.getPassword())); // ✅ hash password

        return parentRepository.save(parent)
                .flatMap(savedParent -> linkChildren(savedParent, dto.getChildrenIds()));
    }

    // -------------------------------
    // Update parent
    // -------------------------------
    public Mono<Parent> updateParent(Long id, ParentDto dto) {
        return parentRepository.findById(id)
                .flatMap(existing -> {
                    existing.setFirstName(dto.getFirstName());
                    existing.setLastName(dto.getLastName());
                    existing.setEmail(dto.getEmail());
                    existing.setPhoneNumber(dto.getPhoneNumber());
                    existing.setUsername(dto.getUsername());
                    if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
                        existing.setPassword(passwordEncoder.encode(dto.getPassword()));
                    }
                    return parentRepository.save(existing)
                            .flatMap(savedParent -> linkChildren(savedParent, dto.getChildrenIds()));
                });
    }

    // -------------------------------
    // Link children to parent
    // -------------------------------
    private Mono<Parent> linkChildren(Parent parent, List<Long> childrenIds) {
        if (childrenIds != null && !childrenIds.isEmpty()) {
            return Flux.fromIterable(childrenIds)
                    .flatMap(childId -> childRepository.findById(childId)
                            .flatMap(child -> {
                                child.setParentId(parent.getId());
                                return childRepository.save(child);
                            }))
                    .then(Mono.just(parent));
        }
        return Mono.just(parent);
    }

    // -------------------------------
    // Delete parent
    // -------------------------------
    public Mono<Void> deleteParent(Long id) {
        return childRepository.findAll()
                .filter(child -> child.getParentId() != null && child.getParentId().equals(id))
                .flatMap(child -> {
                    child.setParentId(null);
                    return childRepository.save(child);
                })
                .then(parentRepository.deleteById(id));
    }

    // -------------------------------
    // Get parent by id
    // -------------------------------
    public Mono<Parent> getParent(Long id) {
        return parentRepository.findById(id);
    }

    // -------------------------------
    // Get all parents
    // -------------------------------
    public Flux<Parent> getAllParents() {
        return parentRepository.findAll();
    }
}
