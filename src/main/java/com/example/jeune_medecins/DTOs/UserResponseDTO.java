package com.example.jeune_medecins.DTOs;

import com.example.jeune_medecins.entities.Reclamation;
import com.example.jeune_medecins.enums.AccountStatus;
import com.example.jeune_medecins.enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
public  class UserResponseDTO extends BaseUserResponseDTO{

}
