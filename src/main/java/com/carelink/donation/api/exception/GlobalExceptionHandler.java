package com.carelink.donation.api.exception;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request){
        List<String> errors = ex.getBindingResult()
                    .getFieldErrors()
                    .stream()
                    .map(erros -> erros.getField() + ": " + erros.getDefaultMessage())
                    .toList();
        
        return ResponseEntity.status(400).body(Map.of(
            "timestamp", LocalDateTime.now(),
            "status", 400,
            "error", "NOT_FOUND",
            "message", errors,
            "path", request.getRequestURI()
        ));
    }


    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> handleBusiness(IllegalArgumentException ex, HttpServletRequest request){
        return ResponseEntity.status(400).body(Map.of(
            "timestamp", LocalDateTime.now(),
            "status", 400,
            "error", "NOT_FOUND",
            "message", ex.getMessage(),
            "path", request.getRequestURI()
        ));
    }
    
    
}