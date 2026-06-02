package com.rms.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateStaffRequest {
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Department is required")
    private String department;

    private double salary;

    public CreateStaffRequest() {}

    public CreateStaffRequest(String email, String password, String username, String department, double salary) {
        this.email = email;
        this.password = password;
        this.username = username;
        this.department = department;
        this.salary = salary;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}
