package com.rms.service;

import com.rms.dto.*;
import com.rms.exception.DuplicateEmailException;
import com.rms.model.*;
import com.rms.repository.*;
import com.rms.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class AuthService {
    private final CustomerRepository customerRepo;
    private final StaffRepository staffRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(CustomerRepository customerRepo, StaffRepository staffRepo, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.customerRepo = customerRepo;
        this.staffRepo = staffRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public LoginResponse login(LoginRequest request) {
        Staff s = staffRepo.findByUsername(request.getEmail()).orElse(null);
        if (s != null && passwordEncoder.matches(request.getPassword(), s.getPassword())) {
            String role = mapDepartmentToRole(s.getDepartment());
            String token = jwtUtil.generateToken(s.getUsername(), role);
            return new LoginResponse(s.getId(), s.getUsername(), s.getUsername(), role, token);
        }
        
        Customer c = customerRepo.findByUsername(request.getEmail()).orElse(null);
        if (c != null && passwordEncoder.matches(request.getPassword(), c.getPassword())) {
            String token = jwtUtil.generateToken(c.getUsername(), "CUSTOMER");
            return new LoginResponse(c.getId(), c.getName(), c.getUsername(), "Customer", token);
        }
        
        throw new IllegalArgumentException("Invalid credentials");
    }

    @Transactional
    public RegisterResponse registerCustomer(RegisterRequest request) {
        if (customerRepo.findByUsername(request.getEmail()).isPresent() || staffRepo.findByUsername(request.getEmail()).isPresent()) {
            throw new DuplicateEmailException("Email already registered");
        }

        Customer customer = new Customer();
        customer.setUsername(request.getEmail());
        customer.setPassword(passwordEncoder.encode(request.getPassword()));
        customer.setName(request.getName());
        customer.setPhone(request.getPhone());
        customer = customerRepo.save(customer);

        String token = jwtUtil.generateToken(customer.getUsername(), "CUSTOMER");
        return new RegisterResponse(customer.getId(), customer.getName(), customer.getUsername(), token, "Customer");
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
