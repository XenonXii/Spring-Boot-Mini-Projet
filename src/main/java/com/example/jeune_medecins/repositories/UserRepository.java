package com.example.jeune_medecins.repositories;

import com.example.jeune_medecins.entities.User;
import com.example.jeune_medecins.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    List<User> findByRole(Role role);
    Optional<User> findByEmail(String email);
    Optional<User> findByCin(String cin);


}
