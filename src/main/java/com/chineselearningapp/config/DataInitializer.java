package com.chineselearningapp.config;

import com.chineselearningapp.entity.User;
import com.chineselearningapp.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    @Bean
    public CommandLineRunner seedTestUser(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            String email = "test@example.com";

            if (userRepository.existsByEmail(email)) {
                log.debug("Seed user already exists: {}", email);
                return;
            }

            User user = new User(
                    email,
                    passwordEncoder.encode("secret123"),
                    "Test User"
            );

            userRepository.save(user);
            log.info("Seeded test user: {}", email);
        };
    }
}