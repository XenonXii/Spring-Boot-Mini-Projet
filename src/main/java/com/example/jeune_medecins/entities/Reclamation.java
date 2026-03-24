package com.example.jeune_medecins.entities;

import com.example.jeune_medecins.enums.ReclamationStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Reclamation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String specialty;

    private int year;

    private LocalDateTime submitDate;

    private String description;

    @Enumerated(EnumType.STRING)
    private ReclamationStatus status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "etablissement_id")
    private Etablissement etablissement;

    @PrePersist
    public void prePersist(){
        if(this.submitDate == null){
            this.submitDate= LocalDateTime.now();
        }
        if(this.status == null){
            this.status= ReclamationStatus.WAITING;
        }
    }
}
