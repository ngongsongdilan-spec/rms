package com.rms.service;

import com.rms.dto.*;
import com.rms.exception.DuplicateEmailException;
import com.rms.exception.ResourceNotFoundException;
import com.rms.model.*;
import com.rms.repository.*;
import com.rms.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserManagementService {
    private final CustomerRepository customerRepo;
    private final StaffRepository staffRepo;
    private final PasswordEncoder passwordEncoder;

    public UserManagementService(CustomerRepository customerRepo, StaffRepository staffRepo, PasswordEncoder passwordEncoder) {
        this.customerRepo = customerRepo;
        this.staffRepo = staffRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UserResponse> getAllUsers() {
        List<UserResponse> users = new ArrayList<>();

        List<Customer> customers = customerRepo.findAll();
        for (Customer c : customers) {
            users.add(new UserResponse(c.getId(), c.getUsername(), c.getName(), c.getUsername(), "Customer", null, c.getPhone()));
        }

        List<Staff> staffList = staffRepo.findAll();
        for (Staff s : staffList) {
            users.add(new UserResponse(s.getId(), s.getUsername(), s.getUsername(), s.getUsername(), mapDepartmentToRole(s.getDepartment()), s.getDepartment(), null));
        }

        return users;
    }

    public List<UserResponse> getAllStaff() {
        return staffRepo.findAll().stream()
                .map(s -> new UserResponse(s.getId(), s.getUsername(), s.getUsername(), s.getUsername(), mapDepartmentToRole(s.getDepartment()), s.getDepartment(), null))
                .collect(Collectors.toList());
    }

    public List<UserResponse> getAllCustomers() {
        return customerRepo.findAll().stream()
                .map(c -> new UserResponse(c.getId(), c.getUsername(), c.getName(), c.getUsername(), "Customer", null, c.getPhone()))
                .collect(Collectors.toList());
    }

    @Transactional
    public UserResponse createStaff(CreateStaffRequest request) {
        if (customerRepo.findByUsername(request.getEmail()).isPresent() || staffRepo.findByUsername(request.getEmail()).isPresent()) {
            throw new DuplicateEmailException("Email already registered");
        }

        Staff staff = createStaffByDepartment(request.getEmail(), request.getPassword(), request.getUsername(), request.getDepartment(), request.getSalary());
        staff = staffRepo.save(staff);

        return new UserResponse(staff.getId(), staff.getUsername(), staff.getUsername(), staff.getUsername(), mapDepartmentToRole(staff.getDepartment()), staff.getDepartment(), null);
    }

    @Transactional
    public UserResponse updateUser(Long id, String userType, UpdateUserRequest request) {
        if ("staff".equalsIgnoreCase(userType)) {
            Staff staff = staffRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Staff", "id", id));
            if (request.getName() != null) staff.setUsername(request.getName());
            if (request.getDepartment() != null) staff.setDepartment(request.getDepartment());
            if (request.getSalary() != null) staff.setSalary(request.getSalary());
            staff = staffRepo.save(staff);
            return new UserResponse(staff.getId(), staff.getUsername(), staff.getUsername(), staff.getUsername(), mapDepartmentToRole(staff.getDepartment()), staff.getDepartment(), null);
        } else {
            Customer customer = customerRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer", "id", id));
            if (request.getName() != null) customer.setName(request.getName());
            if (request.getPhone() != null) customer.setPhone(request.getPhone());
            customer = customerRepo.save(customer);
            return new UserResponse(customer.getId(), customer.getUsername(), customer.getName(), customer.getUsername(), "Customer", null, customer.getPhone());
        }
    }

    @Transactional
    public void deleteUser(Long id, String userType) {
        if ("staff".equalsIgnoreCase(userType)) {
            Staff staff = staffRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Staff", "id", id));
            staffRepo.delete(staff);
        } else {
            Customer customer = customerRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer", "id", id));
            customerRepo.delete(customer);
        }
    }

    private Staff createStaffByDepartment(String email, String password, String username, String department, double salary) {
        Staff staff;
        switch (department.toLowerCase()) {
            case "management":
                staff = new Manager();
                break;
            case "floor":
                staff = new Waiter();
                break;
            case "kitchen":
                staff = new Chef();
                break;
            case "front desk":
                staff = new Cashier();
                break;
            default:
                throw new IllegalArgumentException("Invalid department: " + department);
        }
        staff.setUsername(email);
        staff.setPassword(passwordEncoder.encode(password));
        staff.setDepartment(department);
        staff.setSalary(salary);
        return staff;
    }

    private String mapDepartmentToRole(String department) {
        if (department == null) return "Staff";
        switch (department.toLowerCase()) {
            case "floor": return "Waiter";
            case "kitchen": return "Chef";
            case "front desk": return "Cashier";
            case "management": return "Admin";
            default: return "Staff";
        }
    }
}
