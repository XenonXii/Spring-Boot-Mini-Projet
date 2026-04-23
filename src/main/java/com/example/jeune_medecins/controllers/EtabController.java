package com.example.jeune_medecins.controllers;

import com.example.jeune_medecins.DTOs.EtabResponseDTO;
import com.example.jeune_medecins.mappers.EtabMapper;
import com.example.jeune_medecins.services.EtabService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EtabController {
    private final EtabService etabService;

    public EtabController(EtabService etabService){
        this.etabService=etabService;
    }

    @GetMapping("/med/etabs/all")
    public ResponseEntity<List<EtabResponseDTO>> getAllEtabs(){
        return ResponseEntity.ok(
                etabService.getAllEtabs()
                        .stream()
                        .map(EtabMapper::toDTO)
                        .toList()
        );
    }

}
