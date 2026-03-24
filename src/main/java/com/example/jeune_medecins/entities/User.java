package com.example.jeune_medecins.entities;

import com.example.jeune_medecins.enums.AccountStatus;
import com.example.jeune_medecins.enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "app_user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;


    @Column(unique = true)
    private String cin;

    private String password;

    private LocalDateTime creationDate;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Enumerated(EnumType.STRING)
    private AccountStatus status;

    //Jeune Medecin Only
    private String specialAttribute;

    //Jeune Medecin Only
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Reclamation> reclamations;

    @PrePersist
    public void prePersist(){
        if(this.creationDate == null){
            this.creationDate= LocalDateTime.now();
        }
        if(this.status == null){
            this.status=AccountStatus.PENDING;
        }
    }

}
