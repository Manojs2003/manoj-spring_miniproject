package com.taskmanager.task_management.service;

import org.springframework.stereotype.Service;

import com.taskmanager.task_management.entity.Role;
import com.taskmanager.task_management.entity.User;
import com.taskmanager.task_management.repository.RoleRepository;
import com.taskmanager.task_management.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    public User createUser(String name, String email, String roleName) {

        if (name == null || name.trim().isEmpty()) {
            throw new RuntimeException("User name cannot be empty");
        }

        if (email == null || email.trim().isEmpty()) {
            throw new RuntimeException("Email cannot be empty");
        }

        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already exists");
        }

        Role role = roleRepository.findByRoleName(roleName)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        User user = new User(name, email, role);
        return userRepository.save(user);
    }
}
