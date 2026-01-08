package com.example.todo.controllers;

import com.example.todo.DTOs.JwtResponseDto;
import com.example.todo.DTOs.LoginRequestDto;
import com.example.todo.DTOs.registerRequestDto;
import com.example.todo.Services.UserService;
import com.example.todo.config.UserPrincipal;
import com.example.todo.entities.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public String register(@RequestBody registerRequestDto dto) {
        User user = userService.userRegister(dto);
        return "successful register with  email  "+ dto.getEmail();
    }

    @GetMapping("/test")
    public String test() {
        return "AuthController is working!";
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponseDto> login(@RequestBody LoginRequestDto dto) {
        JwtResponseDto response = userService.login(dto);
        return ResponseEntity.ok(response);
    }
    private Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not authenticated.");
        }
        Object principal = authentication.getPrincipal();
        if (principal instanceof UserPrincipal userPrincipal) {
            return userPrincipal.getId();
        } else {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Cannot determine authenticated user ID.");
        }
    }

}
