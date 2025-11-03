package com.padaria.api.controller;

// 💡 Pacote que o Handler está buscando

import lombok.AllArgsConstructor; // Necessário se você usa Lombok (@Data, @AllArgsConstructor)
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ExceptionDetails {
    private LocalDateTime timestamp;
    private Integer status;
    private String message;
    private String details;
}