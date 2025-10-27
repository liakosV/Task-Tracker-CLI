package com.roadmap.task_tracker_cli.dao;

import com.roadmap.task_tracker_cli.core.TaskStorage;
import com.roadmap.task_tracker_cli.model.Task;
import com.roadmap.task_tracker_cli.model.static_data.Status;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ITaskDaoImpl implements ITaskDao{
    private final List<Task> tasks;

    public ITaskDaoImpl() {
        this.tasks = TaskStorage.loadTask();
    }

    @Override
    public Task insert(Task task) {
        if (task == null) return null;

        Long nextId = tasks.isEmpty() ? 1 : tasks.get(tasks.size() - 1).getId() + 1;
        task.setId(nextId);

        tasks.add(task);
        TaskStorage.saveTask(tasks);
        return task;
    }

    @Override
    public Task update(Long id, Task task) {
        Task existingTask = tasks.get(getIndexById(id));

        if (!task.getDescription().isBlank()) {
            existingTask.setDescription(task.getDescription());
        }

        if (task.getStatus() != null) {
            existingTask.setStatus(task.getStatus());
        }

        existingTask.setUpdatedAt(LocalDateTime.now());

        TaskStorage.saveTask(tasks);

        return existingTask;

    }

    @Override
    public void delete(Long id) {
        tasks.removeIf(t -> t.getId().equals(id));
        TaskStorage.saveTask(tasks);
    }

    @Override
    public List<Task> getAll() {
        return List.copyOf(tasks);
    }

    @Override
    public List<Task> getAllByStatus(Status status) {
        return tasks.stream()
                .filter(t -> t.getStatus().equals(status))
                .toList();
    }

    private int getIndexById(Long id) {
        int positionToReturn = -1;

        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().equals(id)) {
                positionToReturn = i;
                break;
            }
        }
        return positionToReturn;
    }
}
