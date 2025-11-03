package com.padaria.api.dto;



import com.fasterxml.jackson.annotation.JsonInclude; // Importação da funcionalidade do Original
import java.time.LocalDateTime;
import java.util.Map;

// ==========================================================
// 💡 CORREÇÃO APLICADA E DESTACADA
// O código original (Lombok) foi substituído por um Java Record.
// A funcionalidade de ignorar campos nulos do JSON foi mantida.
// ==========================================================

/**
 * Record DTO para padronizar o corpo da resposta de erro da API.
 * Estrutura completa para 5 argumentos (necessária para erros de validação).
 */
@JsonInclude(JsonInclude.Include.NON_NULL) // ⬅️ Mantém a funcionalidade do código original (JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        // 1º argumento: Código de status HTTP
        Integer status,
        // 2º argumento: Razão ou tipo do erro
        String error,
        // 3º argumento: Mensagem detalhada
        String message,
        // 4º argumento: Data e hora do erro
        LocalDateTime timestamp,
        // 5º argumento: Mapa opcional de erros de campo
        Map<String, String> errors
) {
    /**
     * Construtor de Conveniência (4 Argumentos)
     * Utilizado para exceções simples (ResourceNotFound, BadRequest, etc.).
     * Ele chama o construtor canônico (5 argumentos) passando 'null' para 'errors'.
     */
    public ErrorResponse(Integer status, String error, String message, LocalDateTime timestamp) {
        this(status, error, message, timestamp, null);
    }
}
// ==========================================================