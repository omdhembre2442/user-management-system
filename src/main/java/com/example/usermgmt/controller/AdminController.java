package com.example.usermgmt.controller;

import com.example.usermgmt.entities.User;
import com.example.usermgmt.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/users/{id}")
    public User getUser(
            @PathVariable Long id) {

        return userService.getUser(id);
    }

    @DeleteMapping("/users/{id}")
    public String deleteUser(
            @PathVariable Long id) {

        userService.deleteUser(id);

        return "User Deleted";
    }

    @PutMapping(
            "/users/{userId}/roles/{roleId}")
    public User assignRole(
            @PathVariable Long userId,
            @PathVariable Long roleId) {

        return userService.assignRole(
                userId,
                roleId);
    }
}