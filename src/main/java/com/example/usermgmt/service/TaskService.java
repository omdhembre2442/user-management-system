package com.example.usermgmt.service;

import com.example.usermgmt.entities.Task;
import com.example.usermgmt.entities.User;
import com.example.usermgmt.repository.TaskRepository;
import com.example.usermgmt.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public Task assignTask(
            Long userId,
            Task task) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User Not Found"));

        task.setAssignedUser(user);

        return taskRepository.save(task);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public List<Task> getUserTasks(Long userId) {
        return taskRepository.findByAssignedUserId(userId);
    }
}