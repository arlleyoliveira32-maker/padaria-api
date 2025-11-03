package com.padaria.api.infrastructure.entitys;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "compras")
@Data
@EqualsAndHashCode(of = "id")
public class Compra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dataCompra;
    private BigDecimal valorTotal;

    // 💡 RELACIONAMENTO 1: Muitas Compras pertencem a Um Usuário.
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false) // Coluna FK na tabela 'compras'
    private Usuario usuario;

    // 💡 RELACIONAMENTO 2: Uma Compra pode ter Muitos Produtos, e um Produto está em Muitas Compras.
    @ManyToMany
    @JoinTable(
            name = "compra_produto", // Tabela intermediária
            joinColumns = @JoinColumn(name = "compra_id"), // FK que aponta para esta Entidade (Compra)
            inverseJoinColumns = @JoinColumn(name = "produto_id") // FK que aponta para a outra Entidade (Padaria)
    )
    private List<Padaria> produtos;
}