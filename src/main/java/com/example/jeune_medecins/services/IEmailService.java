package com.example.jeune_medecins.services;

import com.example.jeune_medecins.entities.User;
import com.example.jeune_medecins.enums.AccountStatus;

public interface IEmailService {

    void sendAccountCreatedEmail(User user);
    void sendAccountDeletedEmail(User user);
    void sendAccountStatusUpdatedEmail(User user, AccountStatus oldStatus, AccountStatus newStatus);
    void sendAccountSuspensionEmail(User user);
    void sendAccountActivationEmail(User user);
    void sendReclamationStatusUpdateEmail(String toEmail, String userName, String reclamationDetails, String oldStatus, String newStatus);
    void sendReclamationCreatedEmail(String toEmail, String userName, String reclamationDetails);
}
