package com.example.jeune_medecins.services;

import com.example.jeune_medecins.entities.Etablissement;
import com.example.jeune_medecins.entities.Reclamation;
import com.example.jeune_medecins.entities.User;
import com.example.jeune_medecins.enums.ReclamationStatus;
import com.example.jeune_medecins.exceptions.EtabNotFoundException;
import com.example.jeune_medecins.exceptions.ReclamationNotFoundException;
import com.example.jeune_medecins.exceptions.UserNotFoundException;
import com.example.jeune_medecins.repositories.EtablissementRepository;
import com.example.jeune_medecins.repositories.ReclamationRepository;
import com.example.jeune_medecins.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReclamationService implements IReclamationService{
    private final ReclamationRepository reclamationRepository;
    private final UserRepository userRepository;
    private final EtablissementRepository etablissementRepository;

    public ReclamationService(ReclamationRepository reclamationRepository,
                              UserRepository userRepository,
                              EtablissementRepository etablissementRepository) {
        this.reclamationRepository = reclamationRepository;
        this.userRepository = userRepository;
        this.etablissementRepository = etablissementRepository;
    }

    @Override
    public List<Reclamation> getAllReclamations() {
        return this.reclamationRepository.findAll();
    }

    @Override
    public List<Reclamation> getReclamationsByUserId(Long userId) {
        return this.reclamationRepository.findByUserId(userId);
    }

    @Override
    public void updateReclamationState(Long id, ReclamationStatus status) {
        Reclamation reclamation = reclamationRepository.findById(id)
                .orElseThrow(() -> new ReclamationNotFoundException("Reclamation not found with id " + id));

        reclamation.setStatus(status);
        reclamationRepository.save(reclamation);
    }

    @Override
    public Reclamation createReclamation(Reclamation reclamation, Long userId, Long etabId) {
        User user=this.userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id" + userId));
        Etablissement etab=this.etablissementRepository.findById(etabId)
                .orElseThrow(() -> new EtabNotFoundException("Etab not found with id" + etabId));

        reclamation.setUser(user);
        reclamation.setEtablissement(etab);
        return this.reclamationRepository.save(reclamation);
    }
}
