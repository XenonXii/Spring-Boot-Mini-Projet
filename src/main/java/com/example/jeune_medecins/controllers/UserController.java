package com.example.jeune_medecins.controllers;

import com.example.jeune_medecins.DTOs.JeuneMedRequestDTO;
import com.example.jeune_medecins.DTOs.JeuneMedResponseDTO;
import com.example.jeune_medecins.DTOs.UserRequestDTO;
import com.example.jeune_medecins.DTOs.UserResponseDTO;
import com.example.jeune_medecins.entities.User;
import com.example.jeune_medecins.enums.AccountStatus;
import com.example.jeune_medecins.mappers.UserMapper;
import com.example.jeune_medecins.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }


    @GetMapping("/agent/users/all")
    public ResponseEntity<List<UserResponseDTO>> getAllUsers(){
        return ResponseEntity.ok(
                userService.getAllUsers()
                        .stream()
                        .map(UserMapper::toDTO)
                        .toList()
        );
    }


    @GetMapping("/agent/jeunemeds/all")
    public ResponseEntity<List<UserResponseDTO>> getAllJeuneMeds(){
        return ResponseEntity.ok(
                userService.getAllJeuneMed()
                        .stream()
                        .map(UserMapper::toDTO)
                        .toList()
        );
    }


    @GetMapping("/agent/directeurs/all")
    public ResponseEntity<List<UserResponseDTO>> getAllDirecteurs(){
        return ResponseEntity.ok(
                userService.getAllDirecteurs()
                        .stream()
                        .map(UserMapper::toDTO)
                        .toList()
        );
    }


    @GetMapping("/agent/agents/all")
    public ResponseEntity<List<UserResponseDTO>> getAllAgents(){
        return ResponseEntity.ok(
                userService.getAllAgents()
                        .stream()
                        .map(UserMapper::toDTO)
                        .toList()
        );
    }

    @PutMapping("/agent/users/update/{id}/status")
    public ResponseEntity<Void> updateAccountStatus(
            @PathVariable Long id,
            @RequestParam AccountStatus status
    ){
        userService.updateUserStatus(id, status);
        return ResponseEntity.noContent().build();
    }


    @DeleteMapping("/agent/users/delete/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable Long id){
        userService.deleteUserAccount(id);
        return ResponseEntity.noContent().build();
    }


    @PostMapping("/register/directeur")
    public ResponseEntity<UserResponseDTO> registerDirecteur(
            @RequestBody UserRequestDTO user
    ){
        User savedUser = userService.registerDirecteur(
                UserMapper.toEntity(user)
        );

        return ResponseEntity.status(201).body(
                UserMapper.toDTO(savedUser)
        );
    }

    @PostMapping("/register/jeune")
    public ResponseEntity<JeuneMedResponseDTO> registerJeuneMed(
            @RequestBody JeuneMedRequestDTO user
    ){
        User savedUser = userService.registerJeune(
                UserMapper.toEntity(user)
        );

        return ResponseEntity.status(201).body(
                UserMapper.toJeuneMedDTO(savedUser)
        );
    }
}
