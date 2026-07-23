package com.chineselearningapp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SignupRequest {

    @Email(message = "Email format is invalid")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 64, message = "Password length must be 6-64")
    private String password;

    @NotBlank(message = "Display name is required")
    @Size(min = 2, max = 30, message = "Display name length must be 2-30")
    private String displayName;

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}