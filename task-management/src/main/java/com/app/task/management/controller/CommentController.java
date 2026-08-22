package com.app.task.management.controller;


import com.app.task.management.dto.CommentRequest;
import com.app.task.management.entity.Comment;
import com.app.task.management.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
public class CommentController {

    @Autowired
    private  CommentService commentService;

    @PostMapping("/api/tasks/{taskId}/comments")
    public Mono<ResponseEntity<Comment>> addComment(@PathVariable Long taskId,
                                                    @RequestBody CommentRequest request,
                                                    @AuthenticationPrincipal Long userId) {
        return commentService.addComment(taskId, request, userId)
                .map(comment -> ResponseEntity.status(HttpStatus.CREATED).body(comment));
    }

    @GetMapping("/api/tasks/{taskId}/comments")
    public Flux<Comment> getCommentsByTask(@PathVariable Long taskId) {
        return commentService.getCommentsByTask(taskId);
    }


    @DeleteMapping("/api/comments/{commentId}")
    public Mono<ResponseEntity<Void>> deleteComment(@PathVariable Long commentId,
                                                    @AuthenticationPrincipal Long requesterId) {
        return commentService.deleteComment(commentId, requesterId)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()));
    }

}


