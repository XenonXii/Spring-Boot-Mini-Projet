package com.example.jeune_medecins.services;

import com.example.jeune_medecins.DTOs.PasswordRequestDTO;
import com.example.jeune_medecins.DTOs.PasswordResetDTO;
import com.example.jeune_medecins.entities.PasswordToken;
import com.example.jeune_medecins.entities.User;
import com.example.jeune_medecins.exceptions.InvalidTokenException;
import com.example.jeune_medecins.exceptions.UserNotFoundException;
import com.example.jeune_medecins.repositories.PasswordTokenRepository;
import com.example.jeune_medecins.repositories.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
public class PasswordService implements IPasswordService {

    private final UserRepository userRepository;
    private final PasswordTokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    @Value("${app.frontend.url:http://localhost:4200}")
    private String frontendUrl;

    public PasswordService(UserRepository userRepository,
                           PasswordTokenRepository tokenRepository,
                           PasswordEncoder passwordEncoder,
                           EmailService emailService) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    @Override
    @Transactional
    public void requestPasswordReset(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));

        // Delete any existing tokens for this user
        tokenRepository.deleteByUserId(user.getId());

        // Create new token
        String tokenValue = UUID.randomUUID().toString();
        LocalDateTime expiryDate = LocalDateTime.now().plusHours(1); // Token valid for 1 hour

        PasswordToken resetToken = new PasswordToken(tokenValue, user, expiryDate);
        tokenRepository.save(resetToken);

        // Send email with reset link
        String resetLink = frontendUrl + "/reset-password?token=" + tokenValue;
        emailService.sendPasswordResetEmail(user, resetLink);

        log.info("Password reset email sent to: {}", email);
    }

    @Override
    @Transactional
    public void resetPassword(String token, String newPassword) {
        // Find token
        PasswordToken resetToken = tokenRepository.findByToken(token)
                .orElseThrow(() -> new InvalidTokenException("Invalid or expired token"));

        // Check if token is expired
        if (resetToken.isExpired()) {
            throw new InvalidTokenException("Token has expired. Please request a new password reset.");
        }

        // Check if token has been used
        if (resetToken.isUsed()) {
            throw new InvalidTokenException("Token has already been used.");
        }

        // Update password
        User user = resetToken.getUser();
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        // Mark token as used
        resetToken.setUsed(true);
        tokenRepository.save(resetToken);

        // Send confirmation email
        emailService.sendPasswordResetConfirmationEmail(user);

        log.info("Password reset successfully for user: {}", user.getEmail());
    }
}