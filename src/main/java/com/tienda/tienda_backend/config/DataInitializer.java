package com.tienda.tienda_backend.config;

import com.tienda.tienda_backend.model.Role;
import com.tienda.tienda_backend.model.User;
import com.tienda.tienda_backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {

            User admin = userRepository
                    .findByUsername("adminbcrypt")
                    .orElse(null);

            if (admin == null) {

                admin = User.builder()
                        .name("Administrador BCrypt")
                        .username("adminbcrypt")
                        .email("admin@tienda.com")
                        .password(passwordEncoder.encode("123456"))
                        .role(Role.ADMIN)
                        .active(true)
                        .build();

                userRepository.save(admin);

                System.out.println("==============================");
                System.out.println("Usuario administrador creado");
                System.out.println("==============================");

            } else {

                admin.setPassword(
                        passwordEncoder.encode("123456")
                );

                admin.setRole(Role.ADMIN);
                admin.setActive(true);

                userRepository.save(admin);

                System.out.println("==============================");
                System.out.println("Contraseña admin actualizada");
                System.out.println("==============================");
            }
        };
    }
}