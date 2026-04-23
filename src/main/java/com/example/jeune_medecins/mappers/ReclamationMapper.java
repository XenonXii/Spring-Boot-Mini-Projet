package com.example.jeune_medecins.mappers;

import com.example.jeune_medecins.DTOs.ReclamationRequestDTO;
import com.example.jeune_medecins.DTOs.ReclamationResponseDTO;
import com.example.jeune_medecins.entities.Reclamation;

import java.net.ResponseCache;

public class ReclamationMapper {
    public static ReclamationResponseDTO toDTO(Reclamation re){
        if(re==null) return null;
        ReclamationResponseDTO reclamationResponseDTO=new ReclamationResponseDTO(
                re.getId(),
                re.getSpecialty(),
                re.getYear(),
                re.getSubmitDate(),
                re.getDescription(),
                re.getStatus().toString(),
                re.getUser().getId(),
                re.getEtablissement().getId(),
                re.getUser().getName(),
                re.getEtablissement().getName()
        );
        return reclamationResponseDTO;
    }

    public static Reclamation toEntity(ReclamationRequestDTO re){
        if (re == null) return null;
        Reclamation r=new Reclamation();
        r.setSpecialty(re.getSpecialty());
        r.setYear(re.getYear());
        r.setDescription(re.getDescription());
        return r;

    }

}
