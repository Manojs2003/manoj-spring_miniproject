package com.taskmanager.task_management.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.taskmanager.task_management.entity.User;
import com.taskmanager.task_management.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> createUser(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String roleName) {

        User user = userService.createUser(name, email, roleName);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }
}
