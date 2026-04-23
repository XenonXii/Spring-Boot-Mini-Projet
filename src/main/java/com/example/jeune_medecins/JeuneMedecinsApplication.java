package com.example.jeune_medecins;

import com.example.jeune_medecins.entities.User;
import com.example.jeune_medecins.enums.AccountStatus;
import com.example.jeune_medecins.enums.Role;
import com.example.jeune_medecins.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class JeuneMedecinsApplication implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public JeuneMedecinsApplication(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public static void main(String[] args) {
        SpringApplication.run(JeuneMedecinsApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Create AGENT user if not exists
        if (userRepository.findByEmail("agent@gmail.com").isEmpty()) {
            User agent = new User();
            agent.setName("Agent User");
            agent.setEmail("agent@gmail.com");
            agent.setCin("99999999");
            agent.setPassword(passwordEncoder.encode("agent123"));
            agent.setRole(Role.AGENT);
            agent.setStatus(AccountStatus.ACTIVE);
            userRepository.save(agent);
            System.out.println("✅ AGENT user created successfully!");
            System.out.println("   Email: agent@hospital.com");
            System.out.println("   Password: agent123");
        } else {
            System.out.println("ℹ️ AGENT user already exists");
        }
    }
}