package com.chineselearningapp.controller;

import com.chineselearningapp.dto.LoginRequest;
import com.chineselearningapp.dto.SignupRequest;
import com.chineselearningapp.entity.User;
import com.chineselearningapp.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/ping")
    public String ping() {
        return "User API is working!";
    }

    @PostMapping("/signup")
    public Map<String, Object> signup(@Valid @RequestBody SignupRequest request) {
        User user = userService.registerUser(
                request.getEmail(),
                request.getPassword(),
                request.getDisplayName()
        );

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Signup success");
        response.put("id", user.getId());
        response.put("email", user.getEmail());
        response.put("displayName", user.getDisplayName());
        return response;
    }

    @PostMapping("/login")
    public Map<String, Object> login(@Valid @RequestBody LoginRequest request) {
        User user = userService.loginUser(
                request.getEmail(),
                request.getPassword()
        );

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Login success");
        response.put("id", user.getId());
        response.put("email", user.getEmail());
        response.put("displayName", user.getDisplayName());
        return response;
    }
}