package com.taskmanager.task_management.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.taskmanager.task_management.entity.Project;
import com.taskmanager.task_management.service.ProjectService;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    public ResponseEntity<Project> createProject(
            @RequestParam String projectName,
            @RequestParam(required = false) Long managerId) {

        Project project = projectService.createProject(projectName, managerId);
        return new ResponseEntity<>(project, HttpStatus.CREATED);
    }
}
