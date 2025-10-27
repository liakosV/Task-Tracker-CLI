package com.roadmap.task_tracker_cli.core;

import com.roadmap.task_tracker_cli.model.Task;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TaskStorage {
    private static final String FILE_PATH = "task.json";
    private static final ObjectMapper mapper = new ObjectMapper();

    public static void saveTask(List<Task> tasks) {
        mapper.writerWithDefaultPrettyPrinter().writeValue(new File(FILE_PATH), tasks);
    }

    public static List<Task> loadTask() {
        File file = new File(FILE_PATH);

        if (!file.exists()) return new ArrayList<>();

        return mapper.readValue(file, new TypeReference<List<Task>>() {});
    }
}
