package com.devtrio.tasks.domain.entity.dto;

import com.devtrio.tasks.domain.entity.TaskPriority;
import com.devtrio.tasks.domain.entity.TaskStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record TaskDto(
        UUID id,
        String title,
        String description,
        LocalDateTime dueDate,
        TaskPriority priority,
        TaskStatus status
) {
}
