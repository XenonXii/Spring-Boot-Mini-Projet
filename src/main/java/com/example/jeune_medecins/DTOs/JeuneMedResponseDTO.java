package com.example.jeune_medecins.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JeuneMedResponseDTO extends BaseUserResponseDTO{
    private String specialAttribute;

}
