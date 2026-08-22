package com.app.task.management.service;


import com.app.task.management.dto.TaskRequest;
import com.app.task.management.dto.TaskDetailsResponse;
import com.app.task.management.entity.Comment;
import com.app.task.management.entity.Label;
import com.app.task.management.entity.Task;
import com.app.task.management.repository.*;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;



@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;
    @Autowired
    private ProjectRepository projectRepository;
    @Autowired
    private CommentRepository commentRepository;
    @Autowired
    private LabelRepository labelRepository;
    @Autowired
    private TaskLabelRepository taskLabelRepository;

    @Autowired
    private UserService userService;


    private static final Set<String> VALID_STATUSES = Set.of("TODO", "IN_PROGRESS", "DONE");
    private static final Set<String> VALID_PRIORITIES = Set.of("LOW", "MEDIUM", "HIGH");


    public Mono<Task> createTask(TaskRequest request, Long requesterId) {
        return validateStatus(request.getStatus())
                .then(validatePriority(request.getPriority()))
                .then(projectRepository.findById(request.getProjectId()))
                .switchIfEmpty(Mono.error(new ValidationException(
                        "Project not found with id: " + request.getProjectId())))
                .flatMap(project -> userService.getUserById(requesterId)
                        .flatMap(requester -> {
                            Long assigneeId = request.getAssigneeId();

                            if ("MEMBER".equals(requester.getRole())) {
                                if (assigneeId == null) {
                                    assigneeId = requesterId;
                                } else if (!assigneeId.equals(requesterId)) {
                                    return Mono.error(new ValidationException(
                                            "Members can only assign tasks to themselves"));
                                }
                            }

                            Task newTask = Task.builder()
                                    .title(request.getTitle())
                                    .description(request.getDescription())
                                    .status(request.getStatus())
                                    .priority(request.getPriority())
                                    .projectId(request.getProjectId())
                                    .assigneeId(assigneeId)
                                    .dueDate(request.getDueDate())
                                    .createdAt(LocalDateTime.now())
                                    .build();
                            return taskRepository.save(newTask);
                        })
                );
    }


    public Mono<Task> getTaskById(Long id) {
        return taskRepository.findById(id)
                .switchIfEmpty(Mono.error(new ValidationException("Task with id " + id + " does not exist")));
    }

    public Flux<Task> getTaskByProject(Long projectId) {
        return taskRepository.findByProjectId(projectId)
                .switchIfEmpty(Mono.error(new ValidationException("Task with project id " + projectId + " does not exist")));
    }



    public Flux<Task> getTaskByAssignee(Long assigneeId) {
        return taskRepository.findByAssigneeId(assigneeId)
                .switchIfEmpty(Mono.error(new ValidationException("Task with assignee id " + assigneeId + " does not exist")));
    }


    public Mono<Task> updateTask(Long taskId, TaskRequest request) {

        return validateStatus(request.getStatus())
                .then(validatePriority(request.getPriority()))
                .then(taskRepository.findById(taskId)
                        .switchIfEmpty(Mono.error(new ValidationException("Task with id " + taskId + " does not exist")))
                        .flatMap(existingTask -> {
                            existingTask.setTitle(request.getTitle());
                            existingTask.setDescription(request.getDescription());
                            existingTask.setStatus(request.getStatus());
                            existingTask.setPriority(request.getPriority());
                            existingTask.setProjectId(request.getProjectId());
                            return taskRepository.save(existingTask);
                        }));
    }


    public Mono<Void> deleteTask(Long taskId) {
        return taskRepository.findById(taskId)
                .switchIfEmpty(Mono.error(new ValidationException("Task with id " + taskId + " does not exist")))
                .flatMap(existingTask -> taskRepository.delete(existingTask));
    }


    public Mono<TaskDetailsResponse> getTaskWithDetails(Long taskId) {

        Mono<Task> task = taskRepository.findById(taskId)
                .switchIfEmpty(Mono.error(new ValidationException("Task with id " + taskId + " does not exist")));

        Mono<List<Comment>> comment = commentRepository.findByTaskIdOrderByCreatedAtAsc(taskId)
                .collectList();

        Mono<List<Label>> labels = taskLabelRepository.findByTaskId(taskId)
                .flatMap(taskLabel -> labelRepository.findById(taskLabel.getLabelId()))
                .collectList();

        return Mono.zip(task, comment, labels)
                .map(tuple -> TaskDetailsResponse.builder()
                        .task(tuple.getT1())
                        .comments(tuple.getT2())
                        .labels(tuple.getT3())
                        .build());
    }






    private Mono<Void> validateStatus(String status) {
        if (!VALID_STATUSES.contains(status)) {
            return Mono.error(new ValidationException("Invalid status: " + status + ". Must be one of " + TaskService.VALID_STATUSES));
        }
        return Mono.empty();
    }

    private Mono<Void> validatePriority(String priority) {
        if (!VALID_PRIORITIES.contains(priority)) {
            return Mono.error(new ValidationException("Invalid priority: " + priority + ". Must be one of " + VALID_PRIORITIES));
        }
        return Mono.empty();
    }



}


