package com.sai.tasktracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sai.tasktracker.model.Task;
import com.sai.tasktracker.repository.TaskRepository;

import java.util.List;

@RestController
@CrossOrigin
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    // Home check
    @GetMapping("/api")
    public String home() {
        return "Task Tracker Running 🚀";
    }

    // Add Task
    @PostMapping("/add")
    public Task addTask(@RequestBody Task task) {
        return taskRepository.save(task);
    }

    // Get All Tasks
    @GetMapping("/tasks")
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Delete Task
    @DeleteMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskRepository.deleteById(id);
        return "Task Deleted";
    }

    // Update Task
    @PutMapping("/update/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
        Task existing = taskRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setTitle(task.getTitle());
            existing.setDescription(task.getDescription());
            existing.setPriority(task.getPriority());
            existing.setStatus(task.getStatus());
            existing.setTaskType(task.getTaskType());
            existing.setStartDate(task.getStartDate());
            existing.setEndDate(task.getEndDate());
            existing.setDueDate(task.getDueDate());

            return taskRepository.save(existing);
        }

        return null;
    }
}