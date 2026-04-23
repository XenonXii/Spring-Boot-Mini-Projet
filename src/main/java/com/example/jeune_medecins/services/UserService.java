package com.example.jeune_medecins.services;

import com.example.jeune_medecins.entities.User;
import com.example.jeune_medecins.enums.AccountStatus;
import com.example.jeune_medecins.enums.Role;
import com.example.jeune_medecins.exceptions.AccountExistsException;
import com.example.jeune_medecins.exceptions.UserNotFoundException;
import com.example.jeune_medecins.repositories.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService implements IUserService {
    public final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final EmailService emailService;

    public UserService(UserRepository us, EmailService emailService) {
        this.userRepository = us;
        this.passwordEncoder = new BCryptPasswordEncoder();
        this.emailService = emailService;
    }

    @Override
    public List<User> getAllUsers() {
        return this.userRepository.findAll();
    }

    @Override
    public List<User> getAllJeuneMed() {
        return this.userRepository.findByRole(Role.MEDECIN);
    }

    @Override
    public List<User> getAllDirecteurs() {
        return this.userRepository.findByRole(Role.DIRECTEUR);
    }

    @Override
    public List<User> getAllAgents() {
        return this.userRepository.findByRole(Role.AGENT);
    }

    @Override
    @Transactional
    public void updateUserStatus(Long id, AccountStatus status) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id " + id));

        AccountStatus oldStatus = user.getStatus();
        user.setStatus(status);
        userRepository.save(user);

        // Send email notification based on new status
        sendStatusUpdateEmail(user, oldStatus, status);
    }

    @Override
    @Transactional
    public void deleteUserAccount(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id " + id));

        // Send deletion email before deleting
        emailService.sendAccountDeletedEmail(user);

        userRepository.deleteById(id);
    }

    @Override
    @Transactional
    public User registerJeune(User user) {
        if (this.userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new AccountExistsException("User with this mail Already Exists");
        }
        if (this.userRepository.findByCin(user.getCin()).isPresent()) {
            throw new AccountExistsException("User with this CIN Already Exists");
        }
        user.setRole(Role.MEDECIN);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(user);

        // Send welcome email
        emailService.sendAccountCreatedEmail(savedUser);

        return savedUser;
    }

    @Override
    @Transactional
    public User registerDirecteur(User user) {
        if (this.userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new AccountExistsException("User with this mail Already Exists");
        }
        if (this.userRepository.findByCin(user.getCin()).isPresent()) {
            throw new AccountExistsException("User with this CIN Already Exists");
        }
        user.setRole(Role.DIRECTEUR);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(user);

        // Send welcome email
        emailService.sendAccountCreatedEmail(savedUser);

        return savedUser;
    }

    private void sendStatusUpdateEmail(User user, AccountStatus oldStatus, AccountStatus newStatus) {
        if (newStatus == AccountStatus.ACTIVE) {
            emailService.sendAccountActivationEmail(user);
        } else if (newStatus == AccountStatus.SUSPENDED) {
            emailService.sendAccountSuspensionEmail(user);
        } else {
            emailService.sendAccountStatusUpdatedEmail(user, oldStatus, newStatus);
        }
    }
}