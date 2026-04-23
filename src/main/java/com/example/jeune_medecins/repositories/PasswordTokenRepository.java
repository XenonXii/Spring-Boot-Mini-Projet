package com.example.jeune_medecins.repositories;

import com.example.jeune_medecins.entities.PasswordToken;
import com.example.jeune_medecins.entities.Reclamation;
import com.example.jeune_medecins.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PasswordTokenRepository extends JpaRepository<PasswordToken,Long> {
    Optional<PasswordToken> findByToken(String token);

    void deleteByUser(User user);

    void deleteByUserId(Long id);
}
