package com.roadmap.task_tracker_cli.dao;

import com.roadmap.task_tracker_cli.model.Task;
import com.roadmap.task_tracker_cli.model.static_data.Status;

import java.util.List;

public interface ITaskDao {



    Task insert(Task task);

    Task update(Long id, Task task);

    void delete(Long id);

    List<Task> getAll();

    List<Task> getAllByStatus(Status status);


}
