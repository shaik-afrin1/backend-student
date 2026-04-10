package com.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import com.project.dto.AuthenticationResponse;
import com.project.entity.User;
import com.project.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*", exposedHeaders = HttpHeaders.AUTHORIZATION)
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(@Valid @RequestBody User user) {
        User savedUser = service.register(user);
        String token = service.generateToken(savedUser);
        AuthenticationResponse response = AuthenticationResponse.fromUser(savedUser, token);
        return ResponseEntity.ok()
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(@RequestBody User user) {
        User authenticatedUser = service.login(user.getEmail(), user.getPassword());
        String token = service.generateToken(authenticatedUser);
        AuthenticationResponse response = AuthenticationResponse.fromUser(authenticatedUser, token);
        return ResponseEntity.ok()
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .body(response);
    }
}
