package com.taskmanager.task_management.controller;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.taskmanager.task_management.entity.Task;
import com.taskmanager.task_management.entity.TaskStatus;
import com.taskmanager.task_management.service.TaskService;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // ✅ CREATE TASK
    @PostMapping
    public ResponseEntity<Task> createTask(
            @RequestParam String title,
            @RequestParam(required = false) String description,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate dueDate,
            @RequestParam Long projectId,
            @RequestParam Long userId) {

        Task task = taskService.createTask(
                title,
                description,
                dueDate,
                projectId,
                userId
        );

        return new ResponseEntity<>(task, HttpStatus.CREATED);
    }
    @GetMapping("/{taskId}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long taskId) {
        Task task = taskService.getTaskById(taskId);
        return ResponseEntity.ok(task);
    }


    // ✅ UPDATE TASK STATUS
    @PutMapping("/{taskId}/status")
    public ResponseEntity<Task> updateTaskStatus(
            @PathVariable Long taskId,
            @RequestParam TaskStatus status,
            @RequestParam(required = false) String reason) {

        Task updatedTask = taskService.updateTaskStatus(taskId, status, reason);
        return ResponseEntity.ok(updatedTask);
    }
}
