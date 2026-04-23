package com.example.jeune_medecins.DTOs;

import com.example.jeune_medecins.enums.Role;

import java.time.LocalDateTime;
import com.example.jeune_medecins.entities.Reclamation;
import com.example.jeune_medecins.enums.AccountStatus;
import com.example.jeune_medecins.enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BaseUserResponseDTO {
    private Long id;

    private String name;

    private String email;

    private String cin;

    private LocalDateTime creationDate;

    private Role role;

    private String status;
}
