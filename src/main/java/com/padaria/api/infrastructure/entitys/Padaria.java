package com.padaria.api.infrastructure.entitys;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Table(name = "produtos_padaria") // Nome da tabela no banco
@Data
public class Padaria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // PK do tipo Long

    private String nome;

    // Garante precisão para valores monetários
    private BigDecimal preco;

    // Não precisamos de mais nada aqui, pois o relacionamento é feito
    // pela Entidade Compra (em uma tabela intermediária).
}

