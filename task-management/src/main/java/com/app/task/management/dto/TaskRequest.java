package com.app.task.management.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskRequest {

    private String title;
    private String description;
    private String status;
    private String priority;
    private Long projectId;
    private Long assigneeId;
    private LocalDateTime dueDate;
}
