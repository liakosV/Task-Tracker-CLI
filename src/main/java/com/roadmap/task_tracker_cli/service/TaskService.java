package com.roadmap.task_tracker_cli.service;

import com.roadmap.task_tracker_cli.dao.ITaskDaoImpl;
import com.roadmap.task_tracker_cli.model.Task;
import com.roadmap.task_tracker_cli.model.static_data.Status;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

@RequiredArgsConstructor
public class TaskService {

    private final Scanner scanner = new Scanner(System.in);
    private final ITaskDaoImpl iTaskDao = new ITaskDaoImpl();

    public Task newTask() {
        Task task = new Task();

        System.out.println("Please give your description of the task you want to create:");
        task.setDescription(scanner.nextLine());

        task.setStatus(Status.TODO);

        task.setCreatedAt(LocalDateTime.now());

        task.setUpdatedAt(LocalDateTime.now());

        return iTaskDao.insert(task);
    }

    public Task updateTask(Long id) {
        scanner.nextLine();

        Task task = new Task();
        task.setId(id);

        System.out.println("Please give a new description(If left blank the description will stay the same):");
        task.setDescription(scanner.nextLine());


        System.out.println("""
                Please give the new status of the task (Give integer 1, 2 or 3):
                1) TODO
                2) IN PROGRESS
                3) DONE""");
        int statusCode = scanner.nextInt();
        switch (statusCode) {
            case 1:
                task.setStatus(Status.TODO);
                break;
            case 2:
                task.setStatus(Status.IN_PROGRESS);
                break;
            case 3:
                task.setStatus(Status.COMPLETED);
                break;
            default:
                System.out.println("Input error. Please give correct values.");
                break;
        }

        task.setUpdatedAt(LocalDateTime.now());

        return iTaskDao.update(id, task);
    }

    public void removeTask(Long id) {
        iTaskDao.delete(id);
    }

    public List<Task> getAllTask() {
        return iTaskDao.getAll();
    }

    public List<Task> getTasksByStatus(Status status) {
        return iTaskDao.getAllByStatus(status);
    }
}
