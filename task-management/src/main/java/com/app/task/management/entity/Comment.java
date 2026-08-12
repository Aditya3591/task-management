package com.app.task.management.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Table("comments")
public class Comment {

    private Long id;

    private String content;

    @Column("task_id")
    private String taskId;

    @Column("user_id")
    private String userId;

    @Column("created_at")
    private LocalDateTime createdAt;
}
