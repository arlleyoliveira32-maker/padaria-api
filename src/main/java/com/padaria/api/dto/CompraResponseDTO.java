package com.padaria.api.dto;



import com.padaria.api.infrastructure.entitys.Compra;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class CompraResponseDTO {

    private Long id;
    private LocalDateTime dataCompra;
    private BigDecimal valorTotal;

    // 💡 CORRIGIDO: O ID do Usuário agora é Long, compatível com a Entidade Usuario
    private Long usuarioId;

    // Construtor de conversão: Compra (Entity) -> CompraResponseDTO
    public CompraResponseDTO(Compra compra) {
        this.id = compra.getId();
        this.dataCompra = compra.getDataCompra();
        this.valorTotal = compra.getValorTotal();

        if (compra.getUsuario() != null) {
            // Assume que compra.getUsuario().getId() retorna Long
            this.usuarioId = compra.getUsuario().getId();
        }
    }
}
