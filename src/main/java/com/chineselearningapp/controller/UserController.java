package com.chineselearningapp.controller;

import com.chineselearningapp.dto.LoginRequest;
import com.chineselearningapp.dto.LogoutRequest;
import com.chineselearningapp.dto.SignupRequest;
import com.chineselearningapp.entity.User;
import com.chineselearningapp.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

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
        log.debug("Signup request received for email={}", request.getEmail());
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
        log.debug("Login request received for email={}", request.getEmail());
        User user = userService.loginUser(
                request.getEmail(),
                request.getPassword()
        );

        log.info("Login succeeded for userId={} email={}", user.getId(), user.getEmail());

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Login success");
        response.put("id", user.getId());
        response.put("email", user.getEmail());
        response.put("displayName", user.getDisplayName());
        return response;
    }

    @PostMapping("/logout")
    public Map<String, Object> logout(@Valid @RequestBody LogoutRequest request) {
        log.debug("Logout request received for email={}", request.getEmail());
        User user = userService.logoutUser(request.getEmail());

        log.info("Logout succeeded for userId={} email={}", user.getId(), user.getEmail());

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Logout success");
        response.put("email", user.getEmail());
        response.put("displayName", user.getDisplayName());
        return response;
    }
}