package com.example.jeune_medecins.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JeuneMedRequestDTO extends BaseUserRequestDTO {
    private String specialAttribute;
}