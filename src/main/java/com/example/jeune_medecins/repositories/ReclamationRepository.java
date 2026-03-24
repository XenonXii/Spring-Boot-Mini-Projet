package com.example.jeune_medecins.repositories;

import com.example.jeune_medecins.entities.Reclamation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReclamationRepository extends JpaRepository<Reclamation,Long> {

    List<Reclamation> findByUserId(Long userId);
}
