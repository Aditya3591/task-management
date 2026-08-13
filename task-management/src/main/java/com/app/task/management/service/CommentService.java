package com.app.task.management.service;


import com.app.task.management.dto.CommentRequest;
import com.app.task.management.entity.Comment;
import com.app.task.management.repository.CommentRepository;
import com.app.task.management.repository.TaskRepository;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.nio.file.AccessDeniedException;
import java.time.LocalDateTime;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private TaskRepository taskRepository;


    public Mono<Comment> addComment(Long taskId , CommentRequest comment , Long userId) {

        return taskRepository.findById(taskId)
                .switchIfEmpty(Mono.error(new Exception("Task with id " + taskId + " does not exist")))
                .flatMap(task -> {
                    Comment newComment = Comment.builder()
                            .taskId(taskId)
                            .content(comment.getContent())
                            .userId(userId)
                            .createdAt(LocalDateTime.now())
                            .build();

                    return commentRepository.save(newComment);
                });




    }

    public Flux<Comment> getCommentsByTask(Long taskId) {
        return commentRepository.findByTaskIdOrderByCreatedAtAsc(taskId);
    }

    public Mono<Void> deleteComment(Long commentId, Long requesterId) {
        return commentRepository.findById(commentId)
                .switchIfEmpty(Mono.error(new ValidationException("Comment not found with id: " + commentId)))
                .flatMap(existingComment -> {
                    if (!existingComment.getUserId().equals(requesterId)) {
                        return Mono.error(new ValidationException("Only the comment author can delete this comment"));
                    }
                    return commentRepository.delete(existingComment);
                });
    }

}
