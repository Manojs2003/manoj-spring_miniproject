package com.taskmanager.task_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taskmanager.task_management.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
