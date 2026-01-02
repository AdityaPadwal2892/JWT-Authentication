package com.example.jwt_auth.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.jwt_auth.Entity.Role;
import com.example.jwt_auth.Entity.User;
import com.example.jwt_auth.repository.repository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadUsers(
            repository repo,
            PasswordEncoder encoder) {

        return args -> {
            if (repo.count() == 0) {

                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole(Role.ROLE_ADMIN);

                User emp = new User();
                emp.setUsername("employee");
                emp.setPassword(encoder.encode("emp123"));
                emp.setRole(Role.ROLE_EMPLOYEE);

                repo.save(admin);
                repo.save(emp);
            }
        };
    }
}
