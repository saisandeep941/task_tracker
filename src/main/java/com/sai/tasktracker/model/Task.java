package com.sai.tasktracker.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    private String priority;   // LOW, MEDIUM, HIGH
    private String status;     // PENDING, COMPLETED

    private String taskType;   // DAILY, WEEKLY, CUSTOM

    private LocalDate startDate;
    private LocalDate endDate;

    private LocalDate dueDate;

    // Getters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getPriority() { return priority; }
    public String getStatus() { return status; }
    public String getTaskType() { return taskType; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public LocalDate getDueDate() { return dueDate; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setPriority(String priority) { this.priority = priority; }
    public void setStatus(String status) { this.status = status; }
    public void setTaskType(String taskType) { this.taskType = taskType; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
}