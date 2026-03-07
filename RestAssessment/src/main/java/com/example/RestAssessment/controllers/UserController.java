package com.example.RestAssessment.controllers;

import com.example.RestAssessment.dto.LoginRequestDTO;
import com.example.RestAssessment.dto.RegisterRequestDTO;
import com.example.RestAssessment.dto.UserResponseDTO;
import com.example.RestAssessment.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;


@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Register User
    @Operation(summary = "Register new user")

    @PostMapping("/register")
    public UserResponseDTO register(@RequestBody RegisterRequestDTO dto){
        return userService.register(dto);
    }

    // Login User
    @PostMapping("/login")
    public UserResponseDTO login(@RequestBody LoginRequestDTO dto){
        return userService.login(dto);
    }

    // Get User By ID
    @GetMapping("/{id}")
    public UserResponseDTO getUserById(@PathVariable Long id){
        return userService.getUserById(id);
    }

}