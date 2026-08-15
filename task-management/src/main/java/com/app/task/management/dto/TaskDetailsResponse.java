package com.app.task.management.dto;


import com.app.task.management.entity.Comment;
import com.app.task.management.entity.Label;
import com.app.task.management.entity.Task;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskDetailsResponse {

    private Task task;
    private List<Label> labels;
    private List<Comment> comments;
}
