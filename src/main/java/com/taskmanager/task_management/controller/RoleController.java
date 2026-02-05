package com.taskmanager.task_management.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.taskmanager.task_management.entity.Role;
import com.taskmanager.task_management.service.RoleService;

@RestController
@RequestMapping("/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    public ResponseEntity<Role> createRole(@RequestParam String roleName) {
        Role role = roleService.createRole(roleName);
        return new ResponseEntity<>(role, HttpStatus.CREATED);
    }
}

