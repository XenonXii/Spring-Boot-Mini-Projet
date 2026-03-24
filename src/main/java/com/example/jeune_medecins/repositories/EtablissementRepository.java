package com.example.jeune_medecins.repositories;

import com.example.jeune_medecins.entities.Etablissement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EtablissementRepository extends JpaRepository<Etablissement,Long> {
}
