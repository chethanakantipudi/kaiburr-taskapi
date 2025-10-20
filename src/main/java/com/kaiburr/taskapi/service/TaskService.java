package com.kaiburr.taskapi.service;

import com.kaiburr.taskapi.model.Task;
import com.kaiburr.taskapi.model.TaskExecution;
import com.kaiburr.taskapi.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Optional<Task> getTask(String id) {
        return taskRepository.findById(id);
    }

    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    public void deleteTask(String id) {
        taskRepository.deleteById(id);
    }

    public List<Task> searchTasks(String name) {
        return taskRepository.findByNameContaining(name);
    }

    // --- Added for command execution ---
    public Task executeTask(String id) {
        Task task = taskRepository.findById(id).orElse(null);
        if (task == null) return null;

        TaskExecution exec = new TaskExecution();
        exec.setStartTime(new Date());
        String output = "";

        try {
            String cmd = task.getCommand();
            // Reject unsafe commands
            if (cmd.contains("rm ") || cmd.contains("shutdown") || cmd.contains("reboot")) {
                output = "Unsafe command rejected!";
            } else {
                Process process = Runtime.getRuntime().exec(cmd);
                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                StringBuilder out = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) out.append(line).append("\n");
                output = out.toString();
                process.waitFor();
            }
        } catch (Exception e) {
            output = "Error: " + e.getMessage();
        }

        exec.setEndTime(new Date());
        exec.setOutput(output);

        List<TaskExecution> executions = task.getTaskExecutions();
        if (executions == null) executions = new ArrayList<>();
        executions.add(exec);
        task.setTaskExecutions(executions);
        taskRepository.save(task);
        return task;
    }
}
