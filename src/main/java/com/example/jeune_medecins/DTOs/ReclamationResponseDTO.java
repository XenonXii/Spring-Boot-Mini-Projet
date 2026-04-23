package com.example.jeune_medecins.DTOs;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReclamationResponseDTO {
    private Long id;

    private String specialty;

    private int year;

    private LocalDateTime submitDate;

    private String description;

    private String status;

    private Long userId;

    private Long etabId;

    private String userName;

    private String etabName;

}
