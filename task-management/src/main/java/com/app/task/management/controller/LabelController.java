package com.app.task.management.controller;

import com.app.task.management.dto.LabelRequest;
import com.app.task.management.entity.Label;
import com.app.task.management.service.LabelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
public class LabelController {

    @Autowired
    private LabelService labelService;

    @PostMapping("/api/labels")
    public Mono<ResponseEntity<Label>> createLabel(@RequestBody LabelRequest request) {
        return labelService.createLabel(request)
                .map(label -> ResponseEntity.status(HttpStatus.CREATED).body(label));
    }

    @GetMapping("/api/labels")
    public Flux<Label> getAllLabels() {
        return labelService.getAllLabels();
    }

    @PostMapping("/api/tasks/{taskId}/labels/{labelId}")
    public Mono<ResponseEntity<Void>> attachLabel(@PathVariable Long taskId, @PathVariable Long labelId) {
        return labelService.attachLabelToTask(taskId, labelId)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()));
    }

    @DeleteMapping("/api/tasks/{taskId}/labels/{labelId}")
    public Mono<ResponseEntity<Void>> detachLabel(@PathVariable Long taskId, @PathVariable Long labelId) {
        return labelService.detachLabelFromTask(taskId, labelId)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()));
    }

    @GetMapping("/api/tasks/{taskId}/labels")
    public Flux<Label> getLabelsForTask(@PathVariable Long taskId) {
        return labelService.getLabelsForTask(taskId);
    }
}