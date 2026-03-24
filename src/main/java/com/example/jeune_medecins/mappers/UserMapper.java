package com.example.jeune_medecins.mappers;

import com.example.jeune_medecins.DTOs.JeuneMedRequestDTO;
import com.example.jeune_medecins.DTOs.JeuneMedResponseDTO;
import com.example.jeune_medecins.DTOs.UserRequestDTO;
import com.example.jeune_medecins.DTOs.UserResponseDTO;
import com.example.jeune_medecins.entities.User;
import com.example.jeune_medecins.enums.Role;

public class UserMapper {
    public static User toEntity(UserRequestDTO dto) {
        if(dto == null) return null;
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setCin(dto.getCin());
        return user;
    }

    public static User toEntity(JeuneMedRequestDTO dto) {
        if(dto == null) return null;
        User user = toEntity((UserRequestDTO) dto);
        user.setSpecialAttribute(dto.getSpecialAttribute());
        return user;
    }



    public static UserResponseDTO toDTO(User user) {
        if (user == null) return null;
        if (user.getRole() != null && user.getRole().equals(Role.MEDECIN)) {
            return toJeuneMedDTO(user);
        }


        UserResponseDTO dto = new UserResponseDTO() {
        };
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setCin(user.getCin());
        dto.setCreationDate(user.getCreationDate());
        dto.setRole(user.getRole());
        dto.setStatus(user.getStatus().toString());
        return dto;
    }

    public static JeuneMedResponseDTO toJeuneMedDTO(User user) {
        if (user == null) return null;

        JeuneMedResponseDTO dto = new JeuneMedResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setCin(user.getCin());
        dto.setCreationDate(user.getCreationDate());
        dto.setRole(user.getRole());
        dto.setStatus(user.getStatus().toString());
        dto.setSpecialAttribute(user.getSpecialAttribute());
        return dto;
    }
}
