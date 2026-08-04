package com.chineselearningapp.controller;

import com.chineselearningapp.entity.User;
import com.chineselearningapp.repository.UserRepository;
import com.chineselearningapp.service.WordService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ProfileController {

    private final UserRepository userRepository;
    private final WordService wordService;

    public ProfileController(UserRepository userRepository, WordService wordService) {
        this.userRepository = userRepository;
        this.wordService = wordService;
    }

    @GetMapping("/{email}")
    public ResponseEntity<Map<String, Object>> getProfile(@PathVariable String email) {
        Map<String, Object> response = new HashMap<>();

        try {
            Optional<User> userOptional = userRepository.findByEmail(email);

            if (userOptional.isEmpty()) {
                response.put("success", false);
                response.put("message", "User not found");
                return ResponseEntity.badRequest().body(response);
            }

            User user = userOptional.get();
            response.put("success", true);
            response.put("user", Map.of(
                    "id", user.getId(),
                    "email", user.getEmail(),
                    "displayName", user.getDisplayName()
            ));
            response.put("stats", Map.of(
                    "totalWords", wordService.getTotalWordCount()
            ));

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error fetching profile: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PutMapping("/{email}")
    public ResponseEntity<Map<String, Object>> updateProfile(
            @PathVariable String email,
            @RequestBody Map<String, String> updates) {
        Map<String, Object> response = new HashMap<>();

        try {
            Optional<User> userOptional = userRepository.findByEmail(email);

            if (userOptional.isEmpty()) {
                response.put("success", false);
                response.put("message", "User not found");
                return ResponseEntity.badRequest().body(response);
            }

            User user = userOptional.get();

            if (updates.containsKey("displayName")) {
                user.setDisplayName(updates.get("displayName"));
            }

            userRepository.save(user);

            response.put("success", true);
            response.put("message", "Profile updated successfully");
            response.put("user", Map.of(
                    "id", user.getId(),
                    "email", user.getEmail(),
                    "displayName", user.getDisplayName()
            ));

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error updating profile: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}
