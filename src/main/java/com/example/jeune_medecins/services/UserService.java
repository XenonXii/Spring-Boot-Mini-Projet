package com.example.jeune_medecins.services;

import com.example.jeune_medecins.entities.User;
import com.example.jeune_medecins.enums.AccountStatus;
import com.example.jeune_medecins.enums.Role;
import com.example.jeune_medecins.exceptions.AccountExistsException;
import com.example.jeune_medecins.repositories.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements IUserService{
    public final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository us){
        this.userRepository=us;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }
    @Override
    public List<User> getAllUsers() {
        return this.userRepository.findAll();
    }

    @Override
    public List<User> getAllJeuneMed() {
        return this.userRepository.findByRole(Role.MEDECIN);
    }

    @Override
    public List<User> getAllDirecteurs() {
        return this.userRepository.findByRole(Role.DIRECTEUR);
    }

    @Override
    public List<User> getAllAgents() {
        return this.userRepository.findByRole(Role.AGENT);
    }

    @Override
    public void updateUserStatus(Long id, AccountStatus status) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id));

        user.setStatus(status);
        userRepository.save(user);
    }

    @Override
    public void deleteUserAccount(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        } else {
            throw new RuntimeException("User not found with id " + id);
        }
    }

    @Override
    public User registerJeune(User user) {
        if(this.userRepository.findByEmail(user.getEmail()).isPresent() ){
            throw new AccountExistsException("User with this mail Already Exists");
        }
        if(this.userRepository.findByCin(user.getCin()).isPresent() ){
            throw new AccountExistsException("User with this CIN Already Exists");
        }
        user.setRole(Role.MEDECIN);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public User registerDirecteur(User user) {
        if(this.userRepository.findByEmail(user.getEmail()).isPresent() ){
            throw new AccountExistsException("User with this mail Already Exists");
        }
        if(this.userRepository.findByCin(user.getCin()).isPresent() ){
            throw new AccountExistsException("User with this CIN Already Exists");
        }
        user.setRole(Role.DIRECTEUR);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }
}
