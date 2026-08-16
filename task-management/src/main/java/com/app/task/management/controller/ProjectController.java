package com.app.task.management.controller;

import com.app.task.management.dto.ProjectRequest;
import com.app.task.management.entity.Project;
import com.app.task.management.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private  ProjectService projectService;



    @PostMapping
    public Mono<ResponseEntity<Project>> createProject(@RequestBody ProjectRequest request,
                                                       @AuthenticationPrincipal Long ownerId) {
        return projectService.createProject(request, ownerId)
                .map(project -> ResponseEntity.status(HttpStatus.CREATED).body(project));
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Project>> getProjectById(@PathVariable Long id) {
        return projectService.getProjectById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());

    }

    @GetMapping
    public Flux<Project> getProjectsByOwner(@RequestParam Long ownerId) {
        return projectService.getProjectByOwner(ownerId);
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<Project>> updateProject(@PathVariable Long id,
                                                       @RequestBody ProjectRequest request,
                                                       @AuthenticationPrincipal Long requesterId) {
        return projectService.updateProject(id, request, requesterId)
                .map(ResponseEntity::ok);
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteProject(@PathVariable Long id,
                                                    @AuthenticationPrincipal Long requesterId) {
        return projectService.deleteProject(id, requesterId)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()));
    }

}

