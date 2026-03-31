package com.devtrio.tasks.mappers;

import com.devtrio.tasks.domain.entity.Task;
import com.devtrio.tasks.domain.entity.dto.TaskDto;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);

}
