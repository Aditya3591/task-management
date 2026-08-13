package com.app.task.management.service;

import com.app.task.management.dto.LabelRequest;
import com.app.task.management.entity.Label;
import com.app.task.management.repository.LabelRepository;
import com.app.task.management.repository.TaskLabelRepository;
import com.app.task.management.repository.TaskRepository;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class LabelService {

    @Autowired
    private LabelRepository labelRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TaskLabelRepository taskLabelRepository;

    public Mono<Label> createLabel(LabelRequest request) {
        return labelRepository.findByName(request.getName())
                .flatMap(existing -> Mono.<Label>error(
                        new ValidationException("Label already exists: " + request.getName())))
                .switchIfEmpty(Mono.defer(() -> {
                    Label newLabel = Label.builder()
                            .name(request.getName())
                            .color(request.getColor())
                            .build();
                    return labelRepository.save(newLabel);
                }));
    }

    public Flux<Label> getAllLabels() {
        return labelRepository.findAll();
    }

    public Mono<Void> attachLabelToTask(Long taskId, Long labelId) {
        Mono<Boolean> taskExists = taskRepository.existsById(taskId);
        Mono<Boolean> labelExists = labelRepository.existsById(labelId);

        return Mono.zip(taskExists, labelExists)
                .flatMap(tuple -> {
                    if (!tuple.getT1()) {
                        return Mono.error(new ValidationException("Task not found with id: " + taskId));
                    }
                    if (!tuple.getT2()) {
                        return Mono.error(new ValidationException("Label not found with id: " + labelId));
                    }
                    return taskLabelRepository.attachLabel(taskId, labelId);
                });
    }

    public Mono<Void> detachLabelFromTask(Long taskId, Long labelId) {
        return taskLabelRepository.detachLabel(taskId, labelId);
    }

    public Flux<Label> getLabelsForTask(Long taskId) {
        return taskLabelRepository.findByTaskId(taskId)
                .flatMap(taskLabel -> labelRepository.findById(taskLabel.getLabelId()));
    }
}