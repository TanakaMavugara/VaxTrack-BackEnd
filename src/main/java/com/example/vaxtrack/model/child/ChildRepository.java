package com.example.vaxtrack.model.child;


import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface ChildRepository extends ReactiveCrudRepository<Child, Long> {


        Flux<Child> findAllByParentId(Long parentId);

}
