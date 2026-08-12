package com.app.task.management.repository;

import com.app.task.management.entity.TaskLabel;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface TaskLabelRepository extends ReactiveCrudRepository<TaskLabel, Long> {


    @Query("SELECT * FROM task_labels WHERE task_id = :taskId")
    Flux<TaskLabel> findByTaskId(Long taskId);

    @Query("SELECT * FROM task_labels WHERE label_id = :labelId")
    Flux<TaskLabel> findByLabelId(Long labelId);

    @Query("INSERT INTO task_labels (task_id, label_id) VALUES (:taskId, :labelId)")
    Mono<Void> attachLabel(Long taskId, Long labelId);

    @Query("DELETE FROM task_labels WHERE task_id = :taskId AND label_id = :labelId")
    Mono<Void> detachLabel(Long taskId, Long labelId);

    @Query("DELETE FROM task_labels WHERE task_id = :taskId")
    Mono<Void> detachAllLabelsFromTask(Long taskId);
}
