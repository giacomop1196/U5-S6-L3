package com.giacomopillitteri.giacomopillitteri.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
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
}
