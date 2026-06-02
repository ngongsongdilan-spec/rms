package com.rms.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@MappedSuperclass
public abstract class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public Account() {
        this.createdAt = LocalDateTime.now();
    }

    public Account(String username, String password) {
        this();
        this.username = username;
        this.password = password;
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public void setUsername(String username) {
        if (username == null || username.trim().isEmpty()) throw new IllegalArgumentException("Username cannot be empty");
        this.username = username;
    }
    public String getPassword() { return password; }
    public void setPassword(String password) {
        if (password == null || password.length() < 4) throw new IllegalArgumentException("Password must be at least 4 characters");
        this.password = password;
    }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public boolean login(String username, String password) {
        try {
            return this.username.equals(username) && this.password.equals(password);
        } catch (NullPointerException e) {
            return false;
        }
    }

    public void checkInfos() {
        System.out.println("[Account] ID: " + id + ", Username: " + username);
    }

    @Override
    public String toString() {
        return "Account{id=" + id + ", username='" + username + "'}";
    }
}
