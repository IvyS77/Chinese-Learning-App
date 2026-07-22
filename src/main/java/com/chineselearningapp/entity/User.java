package com.chineselearningapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
    
    @Id
    @GeneratedValue(strategy =
        GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false, unique = true)
        private String email;
    
        @Column(nullable = false)
        private String password;
    
        @Column(nullable = false)
        private String displayName;
    
        public User() {
        }
    
        public User(String email, String password, String displayName) {
            this.email = email;
            this.password = password;
            this.displayName = displayName;
        }
    
        public Long getId() {
            return id;
        }
    
        public String getEmail() {
            return email;
        }
    
        public String getPassword() {
            return password;
        }
    
        public String getDisplayName() {
            return displayName;
        }
    
        public void setId(Long id) {
            this.id = id;
        }
    
        public void setEmail(String email) {
            this.email = email;
        }
    
        public void setPassword(String password) {
            this.password = password;
        }
    
        public void setDisplayName(String displayName) {
            this.displayName = displayName;
        }
}
