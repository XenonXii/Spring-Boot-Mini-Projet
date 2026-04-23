package com.example.jeune_medecins.services;

import com.example.jeune_medecins.DTOs.PasswordRequestDTO;
import com.example.jeune_medecins.DTOs.PasswordResetDTO;

public interface IPasswordService {
    void requestPasswordReset(String email);
    void resetPassword(String token, String newPassword);
}