package com.taskmanager.task_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taskmanager.task_management.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
