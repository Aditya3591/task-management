package com.app.task.management.service;


import com.app.task.management.dto.ProjectRequest;
import com.app.task.management.entity.Project;
import com.app.task.management.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    public Mono<Project> createProject(ProjectRequest projectRequest, Long ownerId) {


        Project newProject = Project.builder()
                .name(projectRequest.getName())
                .description(projectRequest.getDescription())
                .ownerId(ownerId)
                .createdAt(LocalDateTime.now())
                .build();

        return projectRepository.save(newProject);

    }

    public Mono<Project> getProjectById(Long Id) {
        return projectRepository.findById(Id);
    }


    public Flux<Project> getProjectByOwner(Long ownerId) {

        return projectRepository.findByOwnerId(ownerId);
    }

    public Mono<Project> updateProject(Long projectId, ProjectRequest projectRequest, Long requesterId) {

        return projectRepository.findById(projectId)
                .switchIfEmpty(Mono.error(new Exception("Project with id " + projectId + " does not exist")))
                .flatMap(existingproject -> {
                    if (!existingproject.getOwnerId().equals(requesterId)) {
                        return Mono.error(new Exception("Project with id " + projectId + " does not exist"));
                    }
                    existingproject.setName(projectRequest.getName());
                    existingproject.setDescription(projectRequest.getDescription());
                    return projectRepository.save(existingproject);
                });
    }


    public Mono<Void> deleteProject(Long projectId, Long requesterId) {

        return projectRepository.findById(projectId)
                .flatMap(existingproject -> {
                    if (!existingproject.getOwnerId().equals(requesterId)) {
                        return Mono.error(new Exception("Project with id " + projectId + " does not exist"));

                    }
                    return projectRepository.delete(existingproject);
                });
    }
}
