package com.example.jeune_medecins.exceptions;

import com.example.jeune_medecins.entities.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountExistsException.class)
    public ResponseEntity<String> handleAgeInsufficient(AccountExistsException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }
    @ExceptionHandler(ReclamationNotFoundException.class)
    public ResponseEntity<String> handleAgeInsufficient(ReclamationNotFoundException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<String> handleAgeInsufficient(UserNotFoundException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(EtabNotFoundException.class)
    public ResponseEntity<String> handleAgeInsufficient(EtabNotFoundException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
