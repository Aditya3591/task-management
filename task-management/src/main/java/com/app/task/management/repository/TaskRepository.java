package com.app.task.management.repository;

import com.app.task.management.entity.Task;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface TaskRepository extends ReactiveCrudRepository<Task, Long> {


    Flux<Task> findByProjectId(Long projectId);

    Flux<Task> findByAssigneeId(Long assigneeId);

    Flux<Task> findByProjectIdAndStatus(Long projectId, String status);

    Flux<Task> findByProjectIdOrderByCreatedAtDesc(Long projectId);
}

