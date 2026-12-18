package com.cashio.config;

import com.cashio.user.AppUser;
import com.cashio.user.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class AdminInitializer {

    @Bean
    CommandLineRunner createAdmin(
            AppUserRepository repository,
            PasswordEncoder encoder,
            @Value("${cashio.admin-email}") String email,
            @Value("${cashio.admin-password}") String password) {

        return args -> {
            if (password == null || password.length() < 14) {
                throw new IllegalStateException(
                    "Admin password must be at least 14 characters"
                );
            }
            if (repository.findByEmail(email).isEmpty()) {
                AppUser admin = new AppUser();
                admin.setName("CASHIO SUPER ADMIN");
                admin.setEmail(email);
                admin.setPassword(encoder.encode(password));
                admin.setRole("SUPER_ADMIN");
                admin.setStatus("ACTIVE");
                repository.save(admin);
            }
        };
    }
}