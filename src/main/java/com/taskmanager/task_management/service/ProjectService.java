package com.taskmanager.task_management.service;

import org.springframework.stereotype.Service;

import com.taskmanager.task_management.entity.Project;
import com.taskmanager.task_management.entity.User;
import com.taskmanager.task_management.repository.ProjectRepository;
import com.taskmanager.task_management.repository.UserRepository;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public ProjectService(ProjectRepository projectRepository,
                          UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    public Project createProject(String projectName, Long managerId) {

        if (projectName == null || projectName.trim().isEmpty()) {
            throw new RuntimeException("Project name cannot be empty");
        }

        User manager = null;
        if (managerId != null) {
            manager = userRepository.findById(managerId)
                    .orElseThrow(() -> new RuntimeException("Manager not found"));
        }

        Project project = new Project(projectName, manager);
        return projectRepository.save(project);
    }
}
