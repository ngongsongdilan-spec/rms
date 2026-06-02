package com.rms.dto;


public class UpdateUserRequest {
    private String name;
    private String phone;
    private String department;
    private Double salary;

    public UpdateUserRequest() {}

    public UpdateUserRequest(String name, String phone, String department, Double salary) {
        this.name = name;
        this.phone = phone;
        this.department = department;
        this.salary = salary;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }
}
