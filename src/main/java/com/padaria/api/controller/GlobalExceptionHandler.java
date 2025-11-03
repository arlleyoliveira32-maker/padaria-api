package com.padaria.api.controller;




import com.padaria.api.exceptions.BadRequestException;
import com.padaria.api.exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

// 💡 A ÚNICA IMPORTAÇÃO DEVE SER ESTA (O Java/IDE a reconhece automaticamente)
// Se a importação não for automática, adicione-a manualmente, mas apenas UMA vez.
// import com.padaria.api.exceptions.handler.ExceptionDetails;


@ControllerAdvice
public class GlobalExceptionHandler {

    // 1. Trata 404 Not Found (ResourceNotFoundException)
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ExceptionDetails> handleResourceNotFoundException(
            ResourceNotFoundException ex, WebRequest request) {

        ExceptionDetails details = new ExceptionDetails(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(details, HttpStatus.NOT_FOUND);
    }

    // 2. Trata 400 Bad Request (BadRequestException - Lógica de Negócio)
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ExceptionDetails> handleBadRequestException(
            BadRequestException ex, WebRequest request) {

        ExceptionDetails details = new ExceptionDetails(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(details, HttpStatus.BAD_REQUEST);
    }

    // 3. Trata 400 Bad Request (MethodArgumentNotValidException - Erros de Validação do DTO)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );

        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
}