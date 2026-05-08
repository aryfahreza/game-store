package com.ary.auth.config;

import java.util.Optional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ary.auth.model.User;
import com.ary.auth.repository.UserRepository;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initUsers(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {

        return args -> {

            Optional<User> adminOptional = userRepository.findByUsername("admin");

            if (adminOptional.isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setEmail("admin@gmail.com");
                admin.setPassword(passwordEncoder.encode("helloworld"));
                admin.setRole("ADMIN");

                userRepository.save(admin);

                System.out.println("ADMIN USER CREATED");
            }

            Optional<User> userOptional = userRepository.findByUsername("user");

            if (userOptional.isEmpty()) {
                User user = new User();
                user.setUsername("user");
                user.setEmail("user@gmail.com");
                user.setPassword(passwordEncoder.encode("helloworld"));
                user.setRole("USER");

                userRepository.save(user);

                System.out.println("USER CREATED");
            }
        };
    }
}