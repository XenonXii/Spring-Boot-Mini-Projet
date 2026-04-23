package com.example.jeune_medecins.controllers;

import com.example.jeune_medecins.DTOs.EtabResponseDTO;
import com.example.jeune_medecins.DTOs.PasswordRequestDTO;
import com.example.jeune_medecins.DTOs.PasswordResetDTO;
import com.example.jeune_medecins.mappers.EtabMapper;
import com.example.jeune_medecins.services.PasswordService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequestMapping("/password")
@RestController
public class PasswordController {

    private final PasswordService passwordService;

    public PasswordController(PasswordService passwordService) {
        this.passwordService = passwordService;
    }

    @PostMapping("/request")
    public ResponseEntity<Map<String, String>> requestPasswordReset(@RequestBody PasswordRequestDTO request) {
        try {
            passwordService.requestPasswordReset(request.getEmail());
            Map<String, String> response = new HashMap<>();
            response.put("message", "If an account exists with that email, you will receive a password reset link.");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            // Don't reveal if email exists or not for security
            Map<String, String> response = new HashMap<>();
            response.put("message", "If an account exists with that email, you will receive a password reset link.");
            return ResponseEntity.ok(response);
        }
    }

    @PostMapping("/reset")
    public ResponseEntity<Map<String, String>> resetPassword(@RequestBody PasswordResetDTO request) {
        try {
            passwordService.resetPassword(request.getToken(), request.getNewPassword());
            Map<String, String> response = new HashMap<>();
            response.put("message", "Password has been reset successfully. You can now log in with your new password.");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> response = new HashMap<>();
            response.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

}
