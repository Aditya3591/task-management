package com.app.task.management.entity;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@NoArgsConstructor

@Table("task_labels")
public class TaskLabel {

    @Column("task_id")
    private Long taskId;

    @Column("label_id")
    private Long labelId;

}
