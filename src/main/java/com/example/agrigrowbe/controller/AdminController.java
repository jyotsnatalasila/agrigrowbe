package com.example.agrigrowbe.controller;

import com.example.agrigrowbe.model.User;
import com.example.agrigrowbe.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserRepository userRepository;

    public AdminController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/users/unsecured")
    public ResponseEntity<List<User>> getAllUsers(@RequestHeader("X-Admin-Password") String adminPassword) {
        if (!adminPassword.equals("jyo123")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        List<User> users = userRepository.findAll();
        return ResponseEntity.ok(users);
    }
}
