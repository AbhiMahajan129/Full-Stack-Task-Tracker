package com.devtrio.tasks.mappers;

import com.devtrio.tasks.domain.entity.TaskList;
import com.devtrio.tasks.domain.entity.dto.TaskListDto;

public interface TaskListMapper {

    TaskList fromDto(TaskListDto taskListDto);

    TaskListDto toDto(TaskList taskList);

}
