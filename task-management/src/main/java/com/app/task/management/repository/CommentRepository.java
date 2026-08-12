package com.app.task.management.repository;

import com.app.task.management.entity.Comment;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface CommentRepository extends ReactiveCrudRepository<Comment, Long> {


    Flux<Comment> findByTaskIdOrderByCreatedAtAsc(Long taskId);


}
