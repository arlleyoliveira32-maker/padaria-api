package com.padaria.api.dto;



import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CompraRequestDTO {

    // 💡 CORREÇÃO FINAL: Usa Long para o ID do Usuário
    @NotNull(message = "O ID do usuário não pode ser nulo")
    private Long usuarioId;

    // 💡 CORREÇÃO FINAL: Usa Long para os IDs dos produtos
    @NotEmpty(message = "A compra deve conter pelo menos um produto")
    private List<Long> produtosIds;
}
