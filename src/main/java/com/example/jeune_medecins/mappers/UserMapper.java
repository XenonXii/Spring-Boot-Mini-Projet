package com.example.jeune_medecins.mappers;

import com.example.jeune_medecins.DTOs.*;
import com.example.jeune_medecins.entities.User;
import com.example.jeune_medecins.enums.Role;

public class UserMapper {

    // Map BaseUserRequestDTO to User (for common fields)
    public static User toEntity(BaseUserRequestDTO dto) {
        if(dto == null) return null;
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setCin(dto.getCin());
        user.setPassword(dto.getPassword());
        return user;
    }

    // Map UserRequestDTO to User (for DIRECTEUR, AGENT)
    public static User toEntity(UserRequestDTO dto) {
        if(dto == null) return null;
        return toEntity((BaseUserRequestDTO) dto);
    }

    // Map JeuneMedRequestDTO to User (for MEDECIN with special attribute)
    public static User toEntity(JeuneMedRequestDTO dto) {
        if(dto == null) return null;
        User user = toEntity((BaseUserRequestDTO) dto);
        user.setSpecialAttribute(dto.getSpecialAttribute());
        return user;
    }

    // Map User to BaseUserResponseDTO (common fields)
    public static BaseUserResponseDTO toBaseDTO(User user) {
        if (user == null) return null;

        BaseUserResponseDTO dto = new BaseUserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setCin(user.getCin());
        dto.setCreationDate(user.getCreationDate());
        dto.setRole(user.getRole());
        dto.setStatus(user.getStatus() != null ? user.getStatus().toString() : null);
        return dto;
    }

    // Map User to UserResponseDTO (for DIRECTEUR, AGENT)
    public static UserResponseDTO toDTO(User user) {
        if (user == null) return null;



        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setCin(user.getCin());
        dto.setCreationDate(user.getCreationDate());
        dto.setRole(user.getRole());
        dto.setStatus(user.getStatus() != null ? user.getStatus().toString() : null);
        return dto;
    }

    // Map User to JeuneMedResponseDTO (for MEDECIN users)
    public static JeuneMedResponseDTO toJeuneMedDTO(User user) {
        if (user == null) return null;

        JeuneMedResponseDTO dto = new JeuneMedResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setCin(user.getCin());
        dto.setCreationDate(user.getCreationDate());
        dto.setRole(user.getRole());
        dto.setStatus(user.getStatus() != null ? user.getStatus().toString() : null);
        dto.setSpecialAttribute(user.getSpecialAttribute());
        return dto;
    }
}