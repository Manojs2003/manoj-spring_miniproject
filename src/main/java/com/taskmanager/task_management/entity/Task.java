package com.taskmanager.task_management.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long taskId;

    @Column(nullable = false)
    private String title;

    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskStatus status;

    private LocalDate dueDate;

    @ManyToOne
    @JoinColumn(name = "project_id", nullable = false)
    @JsonIgnore
    private Project project;

    @ManyToOne
    @JoinColumn(name = "assigned_user_id", nullable = false)
    @JsonIgnore
    private User assignedUser;

    // Constructors
    public Task() {
    }

    public Task(String title,
                String description,
                LocalDate dueDate,
                Project project,
                User assignedUser) {

        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.project = project;
        this.assignedUser = assignedUser;
        this.status = TaskStatus.PENDING;
    }

    // Getters
    public Long getTaskId() {
        return taskId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    // ✅ REQUIRED for status update logic
    public void setStatus(TaskStatus status) {
        this.status = status;
    }
}
