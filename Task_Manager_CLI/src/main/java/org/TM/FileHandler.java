package org.Spring;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class FileHandler {

    private static final String FILE_PATH = "tasks.json";

    // Save Tasks
    public void saveTasks(List<Task> tasks) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(FILE_PATH), tasks);
            System.out.println(">> Tasks saved successfully.");
        } catch (Exception e) {
            System.out.println(">> ERROR saving tasks: " + e.getMessage());
        }
    }

    // Load Tasks
    public List<Task> loadTasks() {
        File file = new File(FILE_PATH);

        if (!file.exists()) {
            System.out.println(">> No existing tasks file found. Starting fresh.");
            return new ArrayList<>();
        }

        try {
            ObjectMapper mapper = new ObjectMapper();
            Task[] taskArray = mapper.readValue(file, Task[].class);
            System.out.println(">> Loaded " + taskArray.length + " task(s) from file.");
            return new ArrayList<>(Arrays.asList(taskArray));
        } catch (Exception e) {
            System.out.println(">> ERROR reading tasks file: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
