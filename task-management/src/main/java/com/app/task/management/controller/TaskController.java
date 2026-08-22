package com.app.task.management.controller;


import com.app.task.management.dto.TaskDetailsResponse;
import com.app.task.management.dto.TaskRequest;
import com.app.task.management.entity.Task;
import com.app.task.management.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping
    public Mono<ResponseEntity<Task>> createTask(@RequestBody TaskRequest request,
                                                 @AuthenticationPrincipal Long requesterId) {
        return taskService.createTask(request, requesterId)
                .map(task -> ResponseEntity.status(HttpStatus.CREATED).body(task));
    }


    @GetMapping("/{id}")
    public Mono<ResponseEntity<Task>> getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id)
                .map(ResponseEntity::ok);

    }

    @GetMapping("/{id}/details")
    public Mono<ResponseEntity<TaskDetailsResponse>> getTaskWithDetails(@PathVariable Long id) {
        return taskService.getTaskWithDetails(id)
                .map(ResponseEntity::ok);
    }

    @GetMapping("/project/{projectId}")
    public Flux<Task> getTasksByProject(@PathVariable Long projectId) {
        return taskService.getTaskByProject(projectId);
    }

    @GetMapping("/assignee/{assigneeId}")
    public Flux<Task> getTasksByAssignee(@PathVariable Long assigneeId) {
        return taskService.getTaskByAssignee(assigneeId);
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<Task>> updateTask(@PathVariable Long id, @RequestBody TaskRequest request) {
        return taskService.updateTask(id, request)
                .map(ResponseEntity::ok);
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteTask(@PathVariable Long id) {
        return taskService.deleteTask(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()));
    }
}
