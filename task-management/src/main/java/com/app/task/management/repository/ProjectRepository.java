package com.app.task.management.repository;

import com.app.task.management.entity.Project;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProjectRepository extends ReactiveCrudRepository<Project, Long> {


    Flux<Project> findByOwnerId(Long id);
}
