package com.chineselearningapp.service;

import com.chineselearningapp.entity.User;
import com.chineselearningapp.exception.BadRequestException;
import com.chineselearningapp.exception.NotFoundException;
import com.chineselearningapp.exception.UnauthorizedException;
import com.chineselearningapp.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(String email, String password, String displayName) {
        if (userRepository.existsByEmail(email)) {
            log.warn("Signup rejected because email already exists: {}", email);
            throw new BadRequestException("Email already exists");
        }

        String encodedPassword = passwordEncoder.encode(password);
        User user = new User(email, encodedPassword, displayName);
        log.debug("Creating user record for email={}", email);
        return userRepository.save(user);
    }

    public User loginUser(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> {
                    log.warn("Login failed because user was not found for email={}", email);
                    return new NotFoundException("User not found");
                });

        if (!passwordEncoder.matches(password, user.getPassword())) {
            log.warn("Login failed because password did not match for email={}", email);
            throw new UnauthorizedException("Invalid password");
        }

        return user;
    }

    public User logoutUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> {
                    log.warn("Logout failed because user was not found for email={}", email);
                    return new NotFoundException("User not found");
                });
    }
}