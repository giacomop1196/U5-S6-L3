package com.giacomopillitteri.giacomopillitteri.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;
import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Gestisce il caso in cui una risorsa non è stata trovata (404)
    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND) // 404 NOT_FOUND
    public ErrorDetails handleNotFound(ResourceNotFoundException e) {
        return new ErrorDetails(e.getMessage(), HttpStatus.NOT_FOUND.value(), LocalDateTime.now());
    }

    record ErrorDetails(String message, int status, LocalDateTime timestamp) {}

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorDetails handleValidationErrors(MethodArgumentNotValidException e) {
        // Raccoglie tutti gli errori di validazione e li formatta
        String errorMessage = e.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .reduce("", (acc, message) -> acc + message + "; ");

        return new ErrorDetails("Errore di validazione: " + errorMessage.trim(), HttpStatus.BAD_REQUEST.value(), LocalDateTime.now());
    }
}
