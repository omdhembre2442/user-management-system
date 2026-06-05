package com.example.usermgmt.controller;

import com.example.usermgmt.entities.Task;
import com.example.usermgmt.entities.User;
import com.example.usermgmt.repository.UserRepository;
import com.example.usermgmt.service.TaskService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final TaskService taskService;

    @GetMapping("/profile")
    public User profile(
            Authentication authentication) {

        String email =
                authentication.getName();

        return userRepository
                .findByEmail(email)
                .orElseThrow();
    }

    @GetMapping("/tasks")
    public List<Task> tasks(
            Authentication authentication) {

        String email =
                authentication.getName();

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow();

        return taskService
                .getUserTasks(
                        user.getId());
    }
}