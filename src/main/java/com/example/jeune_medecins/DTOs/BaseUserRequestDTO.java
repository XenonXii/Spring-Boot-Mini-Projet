package com.example.jeune_medecins.DTOs;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BaseUserRequestDTO {
    private String name;
    private String email;
    private String cin;
    private String password;
}
