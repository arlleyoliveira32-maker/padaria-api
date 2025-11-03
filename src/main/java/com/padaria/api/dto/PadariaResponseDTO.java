package com.padaria.api.dto;



import com.padaria.api.infrastructure.entitys.Padaria;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class PadariaResponseDTO {

    private Long id;
    private String nome;
    private BigDecimal preco;

    public PadariaResponseDTO(Padaria padaria) {
        this.id = padaria.getId();
        this.nome = padaria.getNome();
        this.preco = padaria.getPreco();
    }
}