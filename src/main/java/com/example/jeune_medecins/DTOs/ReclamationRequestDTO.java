package com.example.jeune_medecins.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReclamationRequestDTO {
    private String specialty;
    private int year;
    private String description;
    private Long etabId;
}
