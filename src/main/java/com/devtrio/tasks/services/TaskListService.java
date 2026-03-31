package com.devtrio.tasks.services;

import com.devtrio.tasks.domain.entity.TaskList;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskListService {
    List<TaskList> listTaskLists();
    TaskList createTaskList(TaskList taskList);
    Optional<TaskList> getTaskList(UUID id);
    TaskList updateTaskList(UUID taskListID, TaskList taskList);
    void deleteTaskList(UUID taskListId);
}
