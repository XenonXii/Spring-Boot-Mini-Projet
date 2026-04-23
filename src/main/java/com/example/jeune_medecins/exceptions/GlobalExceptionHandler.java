package com.example.jeune_medecins.exceptions;

import com.example.jeune_medecins.entities.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountExistsException.class)
    public ResponseEntity<String> handleAccountExistent(AccountExistsException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }
    @ExceptionHandler(ReclamationNotFoundException.class)
    public ResponseEntity<String> handleReclamationNotFound(ReclamationNotFoundException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<String> handleUserNotFound(UserNotFoundException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(EtabNotFoundException.class)
    public ResponseEntity<String> handleEtabNotFound(EtabNotFoundException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }


    @ExceptionHandler(AccountUnactiveException.class)
    public ResponseEntity<String> handleAccountUnactive(AccountUnactiveException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(InvalidTokenException.class)
    public ResponseEntity<String> HnadleInvalidTokenException(InvalidTokenException e){
        return ResponseEntity.badRequest().body(e.getMessage());
    }


}
