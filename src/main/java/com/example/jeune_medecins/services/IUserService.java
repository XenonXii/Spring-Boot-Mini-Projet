package com.example.jeune_medecins.services;

import com.example.jeune_medecins.entities.User;
import com.example.jeune_medecins.enums.AccountStatus;

import java.util.List;

public interface IUserService {
    public List<User> getAllUsers();
    public List<User> getAllJeuneMed();
    public List<User> getAllDirecteurs();
    public List<User> getAllAgents();
    public void updateUserStatus(Long id, AccountStatus status);
    public void deleteUserAccount(Long id);
    public User registerJeune(User user);
    public User registerDirecteur(User user);
}
