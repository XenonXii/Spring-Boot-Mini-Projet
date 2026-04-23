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
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class ReclamationService implements IReclamationService {
    private final ReclamationRepository reclamationRepository;
    private final UserRepository userRepository;
    private final EtablissementRepository etablissementRepository;
    private final EmailService emailService;

    public ReclamationService(ReclamationRepository reclamationRepository,
                              UserRepository userRepository,
                              EtablissementRepository etablissementRepository,
                              EmailService emailService) {
        this.reclamationRepository = reclamationRepository;
        this.userRepository = userRepository;
        this.etablissementRepository = etablissementRepository;
        this.emailService = emailService;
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
    @Transactional
    public void updateReclamationState(Long id, ReclamationStatus status) {
        Reclamation reclamation = reclamationRepository.findById(id)
                .orElseThrow(() -> new ReclamationNotFoundException("Reclamation not found with id " + id));

        ReclamationStatus oldStatus = reclamation.getStatus();
        reclamation.setStatus(status);
        reclamationRepository.save(reclamation);

        // Send email notification about status change
        sendStatusUpdateEmail(reclamation, oldStatus, status);
    }

    @Override
    public Reclamation createReclamation(Reclamation reclamation, Long userId, Long etabId) {
        User user = this.userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id " + userId));
        Etablissement etab = this.etablissementRepository.findById(etabId)
                .orElseThrow(() -> new EtabNotFoundException("Etab not found with id " + etabId));

        reclamation.setUser(user);
        reclamation.setEtablissement(etab);
        Reclamation savedReclamation = this.reclamationRepository.save(reclamation);

        // Send email confirmation for reclamation submission
        sendCreatedEmail(savedReclamation);

        return savedReclamation;
    }

    // ========== PRIVATE EMAIL METHODS ==========

    private void sendStatusUpdateEmail(Reclamation reclamation, ReclamationStatus oldStatus, ReclamationStatus newStatus) {
        try {
            User user = reclamation.getUser();

            String reclamationDetails = String.format(
                    "• ID: %d\n• Specialty: %s\n• Year: %d\n• Establishment: %s",
                    reclamation.getId(),
                    reclamation.getSpecialty(),
                    reclamation.getYear(),
                    reclamation.getEtablissement() != null ? reclamation.getEtablissement().getName() : "N/A"
            );

            emailService.sendReclamationStatusUpdateEmail(
                    user.getEmail(),
                    user.getName(),
                    reclamationDetails,
                    oldStatus != null ? oldStatus.name() : "WAITING",
                    newStatus != null ? newStatus.name() : "UNKNOWN"
            );
        } catch (Exception e) {
            log.error("Failed to send reclamation status update email", e);
        }
    }

    private void sendCreatedEmail(Reclamation reclamation) {
        try {
            User user = reclamation.getUser();

            String reclamationDetails = String.format(
                    "• ID: %d\n• Specialty: %s\n• Year: %d\n• Establishment: %s\n• Status: %s",
                    reclamation.getId(),
                    reclamation.getSpecialty(),
                    reclamation.getYear(),
                    reclamation.getEtablissement() != null ? reclamation.getEtablissement().getName() : "N/A",
                    reclamation.getStatus() != null ? reclamation.getStatus().name() : "WAITING"
            );

            emailService.sendReclamationCreatedEmail(
                    user.getEmail(),
                    user.getName(),
                    reclamationDetails
            );
        } catch (Exception e) {
            log.error("Failed to send reclamation created email", e);
        }
    }
}