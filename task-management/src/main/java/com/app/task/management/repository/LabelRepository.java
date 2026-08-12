package com.app.task.management.repository;

import com.app.task.management.entity.Label;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface LabelRepository extends ReactiveCrudRepository<Label, Long> {

    Mono<Label> findByName(String name);
}
