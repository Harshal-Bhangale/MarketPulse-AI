package com.marketpulse.auth_service.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.marketpulse.auth_service.entity.UserAuth;
import com.marketpulse.auth_service.repository.AuthRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initAdmin(AuthRepository repo, PasswordEncoder encoder) {
        return args -> {

            if (!repo.existsByRole("ADMIN")) {

                UserAuth admin = new UserAuth();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole("ADMIN");

                repo.save(admin);
            }
        };
    }
}