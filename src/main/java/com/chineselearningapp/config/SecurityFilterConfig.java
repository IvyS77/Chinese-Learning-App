package com.chineselearningapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityFilterConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/index.html", "/auth.html", "/home", "/home.html",
                                "/add-words.html", "/view-words.html", "/add-words", "/view-words",
                                "/profile", "/profile.html", "/dashboard", "/dashboard.html", "/categories", "/categories.html",
                                "/word-detail", "/word-detail.html", "/practice", "/practice.html",
                                "/api/users/**", "/api/words/**", "/api/categories/**", "/api/profile/**", "/api/dictionary/**", "/api/practice/**", "/api/usage/**",
                                "/h2-console/**", "/static/**", "/**/*.css", "/**/*.js", "/**/*.ico").permitAll()
                        .anyRequest().authenticated()
                )
                .headers(headers -> headers.frameOptions(frame -> frame.disable()))
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}