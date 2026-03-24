package com.example.jeune_medecins.controllers;

import com.example.jeune_medecins.DTOs.ReclamationRequestDTO;
import com.example.jeune_medecins.DTOs.ReclamationResponseDTO;
import com.example.jeune_medecins.entities.Reclamation;
import com.example.jeune_medecins.enums.ReclamationStatus;
import com.example.jeune_medecins.mappers.ReclamationMapper;
import com.example.jeune_medecins.services.ReclamationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static java.util.stream.Collectors.toList;

@RestController
public class ReclamationController {

    private final ReclamationService reclamationService;

    public ReclamationController(ReclamationService reclamationService) {
        this.reclamationService = reclamationService;
    }

    @GetMapping("/directeur/reclamations/all")
    public ResponseEntity<List<ReclamationResponseDTO>> getAllReclamations() {
        return ResponseEntity.ok(
                reclamationService.getAllReclamations()
                        .stream()
                        .map(ReclamationMapper::toDTO)
                        .toList()
        );
    }

    @GetMapping("/directeur/reclamations/user/{userId}")
    public ResponseEntity<List<ReclamationResponseDTO>> getReclamationsByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(
                reclamationService.getReclamationsByUserId(userId)
                        .stream()
                        .map(ReclamationMapper::toDTO)
                        .toList()
        );
    }

    @PostMapping("/jeunemed/reclamations/create")
    public ResponseEntity<ReclamationResponseDTO> createReclamation(
            @RequestBody ReclamationRequestDTO dto,
            @RequestParam Long userId,
            @RequestParam Long etabId
    ) {
        Reclamation r = ReclamationMapper.toEntity(dto);
        Reclamation saved = reclamationService.createReclamation(r, userId, etabId);
        return ResponseEntity.ok(ReclamationMapper.toDTO(saved));
    }

    @PutMapping("/directeur/reclamations/update/{id}/status")
    public ResponseEntity<Void> updateReclamationState(
            @PathVariable Long id,
            @RequestParam ReclamationStatus status
    ) {
        reclamationService.updateReclamationState(id, status);
        return ResponseEntity.noContent().build();
    }
}
