package com.flaco.sessioncookietemplate.bootstrap;

import com.flaco.sessioncookietemplate.enums.Role;
import com.flaco.sessioncookietemplate.entity.User;
import com.flaco.sessioncookietemplate.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @SuppressWarnings("null")
    @Bean
    public CommandLineRunner initDatabase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Check x evitare duplicati (utile se cambio db da H2 a MySQL)
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = User.builder()
                        .username("admin")
                        .password(passwordEncoder.encode("password123")) // sempre cryptare!!!
                        .role(Role.ROLE_ADMIN)
                        .build();
                
                userRepository.save(admin);
                System.out.println("User ADMIN created: username='admin', password='password123'");
            }
        };
    }
}