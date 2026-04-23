package com.example.jeune_medecins.services;

import com.example.jeune_medecins.entities.User;
import com.example.jeune_medecins.enums.AccountStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.email.from}")
    private String fromEmail;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendAccountCreatedEmail(User user) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(user.getEmail());
            message.setSubject("Welcome to Jeune Medecins Platform");

            String emailBody = String.format(
                    "Hello %s,\n\n" +
                            "Your account has been successfully created on the Jeune Medecins platform.\n\n" +
                            "Account Details:\n" +
                            "• Email: %s\n" +
                            "• Role: %s\n" +
                            "• Status: %s\n\n" +
                            "Best regards,\n" +
                            "Jeune Medecins Team",
                    user.getName(),
                    user.getEmail(),
                    user.getRole().name(),
                    user.getStatus() != null ? user.getStatus().name() : "PENDING"
            );

            message.setText(emailBody);
            mailSender.send(message);
            log.info("Account created email sent to: {}", user.getEmail());
        } catch (Exception e) {
            log.error("Failed to send account created email to: {}", user.getEmail(), e);
        }
    }

    public void sendAccountStatusUpdatedEmail(User user, AccountStatus oldStatus, AccountStatus newStatus) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(user.getEmail());
            message.setSubject("Your Account Status Has Been Updated");
            message.setText(String.format(
                    "Dear %s,\n\n" +
                            "Your account status has been updated.\n\n" +
                            "Previous Status: %s\n" +
                            "New Status: %s\n\n" +
                            "Best regards,\n" +
                            "Medical App Team",
                    user.getName(),
                    oldStatus.name(),
                    newStatus.name()
            ));
            mailSender.send(message);
            log.info("Account status update email sent to: {}", user.getEmail());
        } catch (Exception e) {
            log.error("Failed to send account status update email to: {}", user.getEmail(), e);
        }
    }

    public void sendAccountDeletedEmail(User user) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(user.getEmail());
            message.setSubject("Your Account Has Been Deleted");
            message.setText(String.format(
                    "Dear %s,\n\n" +
                            "We regret to inform you that your account on the Medical App platform has been deleted.\n\n" +
                            "If you believe this was an error, please contact the administrator.\n\n" +
                            "Best regards,\n" +
                            "Medical App Team",
                    user.getName()
            ));
            mailSender.send(message);
            log.info("Account deletion email sent to: {}", user.getEmail());
        } catch (Exception e) {
            log.error("Failed to send account deletion email to: {}", user.getEmail(), e);
        }
    }

    public void sendAccountActivationEmail(User user) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(user.getEmail());
            message.setSubject("Your Account Has Been Activated");
            message.setText(String.format(
                    "Dear %s,\n\n" +
                            "Your account has been activated. You can now log in to the platform.\n\n" +
                            "Login URL: http://localhost:4200/login\n\n" +
                            "Best regards,\n" +
                            "Medical App Team",
                    user.getName()
            ));
            mailSender.send(message);
            log.info("Account activation email sent to: {}", user.getEmail());
        } catch (Exception e) {
            log.error("Failed to send account activation email to: {}", user.getEmail(), e);
        }
    }

    public void sendAccountSuspensionEmail(User user) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(user.getEmail());
            message.setSubject("Your Account Has Been Suspended");
            message.setText(String.format(
                    "Dear %s,\n\n" +
                            "Your account has been suspended. Please contact the administrator for more information.\n\n" +
                            "Best regards,\n" +
                            "Medical App Team",
                    user.getName()
            ));
            mailSender.send(message);
            log.info("Account suspension email sent to: {}", user.getEmail());
        } catch (Exception e) {
            log.error("Failed to send account suspension email to: {}", user.getEmail(), e);
        }
    }

    public void sendReclamationStatusUpdateEmail(String toEmail, String userName, String reclamationDetails, String oldStatus, String newStatus) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Reclamation Status Update - Jeune Medecins");

            String emailBody = String.format(
                    "Dear %s,\n\n" +
                            "Your reclamation status has been updated.\n\n" +
                            "Reclamation Details:\n" +
                            "%s\n" +
                            "• Previous Status: %s\n" +
                            "• New Status: %s\n\n" +
                            "Best regards,\n" +
                            "Jeune Medecins Team",
                    userName,
                    reclamationDetails,
                    oldStatus,
                    newStatus
            );

            message.setText(emailBody);
            mailSender.send(message);
            log.info("Reclamation status update email sent to: {}", toEmail);
        } catch (Exception e) {
            log.error("Failed to send reclamation status update email to: {}", toEmail, e);
        }
    }

    public void sendReclamationCreatedEmail(String toEmail, String userName, String reclamationDetails) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Reclamation Submitted Successfully - Jeune Medecins");

            String emailBody = String.format(
                    "Dear %s,\n\n" +
                            "Your reclamation has been submitted successfully.\n\n" +
                            "Reclamation Details:\n" +
                            "%s\n\n" +
                            "You will be notified when your reclamation is processed.\n\n" +
                            "Best regards,\n" +
                            "Jeune Medecins Team",
                    userName,
                    reclamationDetails
            );

            message.setText(emailBody);
            mailSender.send(message);
            log.info("Reclamation created email sent to: {}", toEmail);
        } catch (Exception e) {
            log.error("Failed to send reclamation created email to: {}", toEmail, e);
        }
    }

    public void sendPasswordResetEmail(User user, String resetLink) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(user.getEmail());
            message.setSubject("Password Reset Request - Jeune Medecins");
            message.setText(String.format(
                    "Dear %s,\n\n" +
                            "We received a request to reset your password.\n\n" +
                            "To reset your password, click the link below (valid for 1 hour):\n\n" +
                            "%s\n\n" +
                            "If you did not request a password reset, please ignore this email.\n\n" +
                            "Best regards,\n" +
                            "Jeune Medecins Team",
                    user.getName(),
                    resetLink
            ));
            mailSender.send(message);
            log.info("Password reset email sent to: {}", user.getEmail());
        } catch (Exception e) {
            log.error("Failed to send password reset email to: {}", user.getEmail(), e);
        }
    }

    public void sendPasswordResetConfirmationEmail(User user) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(user.getEmail());
            message.setSubject("Password Reset Confirmation - Jeune Medecins");
            message.setText(String.format(
                    "Dear %s,\n\n" +
                            "Your password has been successfully reset.\n\n" +
                            "If you did not perform this action, please contact us immediately.\n\n" +
                            "Best regards,\n" +
                            "Jeune Medecins Team",
                    user.getName()
            ));
            mailSender.send(message);
            log.info("Password reset confirmation email sent to: {}", user.getEmail());
        } catch (Exception e) {
            log.error("Failed to send password reset confirmation email to: {}", user.getEmail(), e);
        }
    }
}