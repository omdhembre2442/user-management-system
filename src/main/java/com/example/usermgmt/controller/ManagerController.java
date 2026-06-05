package com.example.usermgmt.controller;

import com.example.usermgmt.entities.Task;
import com.example.usermgmt.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/manager")
@RequiredArgsConstructor
public class ManagerController {

    private final TaskService taskService;

    @PostMapping(
            "/tasks/assign/{userId}")
    public Task assignTask(

            @PathVariable Long userId,

            @RequestBody Task task) {

        return taskService.assignTask(
                userId,
                task);
    }

    @GetMapping("/tasks")
    public List<Task> getAllTasks() {

        return taskService.getAllTasks();
    }
}
