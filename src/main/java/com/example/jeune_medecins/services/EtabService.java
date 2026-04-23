package com.example.jeune_medecins.services;

import com.example.jeune_medecins.entities.Etablissement;
import com.example.jeune_medecins.repositories.EtablissementRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtabService implements IEtabService{
    private final EtablissementRepository etablissementRepository;

    public EtabService(EtablissementRepository etablissementRepository){
        this.etablissementRepository=etablissementRepository;
    }


    @Override
    public List<Etablissement> getAllEtabs() {
        return this.etablissementRepository.findAll();
    }
}
