package com.rms.security;

import com.rms.repository.CustomerRepository;
import com.rms.repository.StaffRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final StaffRepository staffRepo;
    private final CustomerRepository customerRepo;

    public CustomUserDetailsService(StaffRepository staffRepo, CustomerRepository customerRepo) {
        this.staffRepo = staffRepo;
        this.customerRepo = customerRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<com.rms.model.Staff> staff = staffRepo.findByUsername(username);
        if (staff.isPresent()) {
            com.rms.model.Staff s = staff.get();
            String role = mapDepartmentToRole(s.getDepartment());
            return User.builder()
                    .username(s.getUsername())
                    .password(s.getPassword())
                    .roles(role)
                    .build();
        }

        Optional<com.rms.model.Customer> customer = customerRepo.findByUsername(username);
        if (customer.isPresent()) {
            com.rms.model.Customer c = customer.get();
            return User.builder()
                    .username(c.getUsername())
                    .password(c.getPassword())
                    .roles("CUSTOMER")
                    .build();
        }

        throw new UsernameNotFoundException("User not found with username: " + username);
    }

    private String mapDepartmentToRole(String department) {
        if (department == null) return "STAFF";
        switch (department.toLowerCase()) {
            case "management": return "ADMIN";
            case "floor": return "WAITER";
            case "kitchen": return "CHEF";
            case "front desk": return "CASHIER";
            default: return "STAFF";
        }
    }
}
