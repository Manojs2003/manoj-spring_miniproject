package com.taskmanager.task_management.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.taskmanager.task_management.entity.*;
import com.taskmanager.task_management.repository.*;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository,
                       ProjectRepository projectRepository,
                       UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    // ✅ CREATE TASK
    public Task createTask(String title,
                           String description,
                           LocalDate dueDate,
                           Long projectId,
                           Long userId) {

        if (title == null || title.trim().isEmpty()) {
            throw new RuntimeException("Task title cannot be empty");
        }

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        if (project.getStatus() == ProjectStatus.ARCHIVED) {
            throw new RuntimeException("Cannot add task to archived project");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getStatus() != UserStatus.ACTIVE) {
            throw new RuntimeException("Task can be assigned only to ACTIVE users");
        }

        if (dueDate != null && dueDate.isBefore(LocalDate.now())) {
            throw new RuntimeException("Due date must be in the future");
        }

        Task task = new Task(title, description, dueDate, project, user);
        return taskRepository.save(task);
    }
    public Task getTaskById(Long taskId) {
        return taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }


    // ✅ UPDATE TASK STATUS
    public Task updateTaskStatus(Long taskId,
                                 TaskStatus newStatus,
                                 String reason) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        // Rule 1: COMPLETED tasks are immutable
        if (task.getStatus() == TaskStatus.COMPLETED) {
            throw new RuntimeException("Completed task cannot be updated");
        }

        // Rule 2: BLOCKED requires reason
        if (newStatus == TaskStatus.BLOCKED) {
            if (reason == null || reason.trim().isEmpty()) {
                throw new RuntimeException("Reason is required when task is BLOCKED");
            }
        }

        // Rule 3: Valid lifecycle transitions
        TaskStatus current = task.getStatus();

        boolean validTransition =
                (current == TaskStatus.PENDING && newStatus == TaskStatus.IN_PROGRESS) ||
                        (current == TaskStatus.IN_PROGRESS && newStatus == TaskStatus.BLOCKED) ||
                        (current == TaskStatus.BLOCKED && newStatus == TaskStatus.IN_PROGRESS) ||
                        (current == TaskStatus.IN_PROGRESS && newStatus == TaskStatus.COMPLETED);

        if (!validTransition) {
            throw new RuntimeException("Invalid task status transition");
        }

        task.setStatus(newStatus);
        return taskRepository.save(task);
    }
}
