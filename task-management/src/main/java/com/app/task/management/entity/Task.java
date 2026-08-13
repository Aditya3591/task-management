package com.app.task.management.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
@Table("tasks")
public class Task {

    @Id
    private Long id;

    @Column("title")
    private String title;

    @Column("description")
    private String description;

    @Column("status")
    private String status;  // TODO, IN_PROGRESS, DONE

    @Column("priority")
    private String priority;  // LOW, MEDIUM, HIGH

    @Column("project_id")
    private Long projectId;

    @Column("assignee_id")
    private Long assigneeId;

    @Column("due_date")
    private LocalDateTime dueDate;

    @Column("created_at")
    private LocalDateTime createdAt;
}
