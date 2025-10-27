package com.roadmap.task_tracker_cli;

import com.roadmap.task_tracker_cli.model.static_data.Status;
import com.roadmap.task_tracker_cli.service.TaskService;

import java.util.Scanner;

public class Main {
    private static final TaskService  taskService = new TaskService();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("""
                Welcome to the Task Tracker.
                Please select an option.
                1) Create a new task.
                2) Update a task.
                3) Delete a task.
                4) Get a list of all the tasks.
                5) Get a list of the tasks with e specific status.
                6) Exit.
                Insert an option:""");

            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    taskService.newTask();
                    System.out.println("\nNew task saved successfully.\n");
                    break;
                case 2:
                    System.out.println("Please insert the id of the task you want to update: ");
                    Long updateId = scanner.nextLong();
                    taskService.updateTask(updateId);
                    System.out.println("\nTask with id " + updateId + " updated successfully.\n");
                    break;
                case 3:
                    System.out.println("Please insert the id of the task you want to delete: ");
                    Long deleteId = scanner.nextLong();
                    taskService.removeTask(deleteId);
                    System.out.println("\nTask with id " + deleteId + " was deleted successfully.\n");
                    break;
                case 4:
                    System.out.println();
                    taskService.getAllTask().forEach(System.out::println);
                    System.out.println();
                    break;
                case 5:
                    System.out.println("""
                    Please give the status of the task you want to view (Give integer 1, 2 or 3):
                    1) TODO
                    2) IN PROGRESS
                    3) DONE""");
                    int statusCode = scanner.nextInt();
                    switch (statusCode) {
                        case 1:
                            System.out.println("\n" + taskService.getTasksByStatus(Status.TODO) + "\n");
                            break;
                        case 2:
                            System.out.println("\n" + taskService.getTasksByStatus(Status.IN_PROGRESS) + "\n");
                            break;
                        case 3:
                            System.out.println("\n" + taskService.getTasksByStatus(Status.COMPLETED) + "\n");
                            break;
                        default:
                            System.out.println("\nInput error. Please give correct values.");
                            break;
                    }
                    break;
                case 6:
                    System.out.println("Thanks for using the application. Good Bye!");
                    return;
                default:
                    System.out.println("Input error. Please give correct values.");
            }
        }
    }
}