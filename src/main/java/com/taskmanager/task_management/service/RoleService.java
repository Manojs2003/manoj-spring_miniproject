package com.taskmanager.task_management.service;

import org.springframework.stereotype.Service;

import com.taskmanager.task_management.entity.Role;
import com.taskmanager.task_management.repository.RoleRepository;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public Role createRole(String roleName) {

        if (roleName == null || roleName.trim().isEmpty()) {
            throw new RuntimeException("Role name cannot be empty");
        }

        if (roleRepository.existsByRoleName(roleName)) {
            throw new RuntimeException("Role already exists");
        }

        Role role = new Role(roleName);
        return roleRepository.save(role);
    }
}
