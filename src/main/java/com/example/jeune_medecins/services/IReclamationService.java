package com.example.jeune_medecins.services;

import com.example.jeune_medecins.entities.Reclamation;
import com.example.jeune_medecins.enums.ReclamationStatus;

import java.util.List;

public interface IReclamationService {
    public List<Reclamation> getAllReclamations();
    public List<Reclamation> getReclamationsByUserId(Long userId);
    public void updateReclamationState(Long id, ReclamationStatus status);
    public Reclamation createReclamation(Reclamation reclamation,Long userId,Long etabId);

}
