package com.example.jeune_medecins.mappers;

import com.example.jeune_medecins.DTOs.EtabResponseDTO;
import com.example.jeune_medecins.entities.Etablissement;

public class EtabMapper {
    public static EtabResponseDTO toDTO(Etablissement e){
        if (e == null) return null;
        EtabResponseDTO etab=new EtabResponseDTO(e.getId(), e.getName());
        return etab;
    }
}
