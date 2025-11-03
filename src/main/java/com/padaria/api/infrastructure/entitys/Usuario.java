package com.padaria.api.infrastructure.entitys;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "usuarios")
@Data
@EqualsAndHashCode(of = "id") // Para garantir o bom funcionamento do JPA
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // PK do tipo Long (Consistente com o projeto)

    private String nome;
    private String cpf;
    private LocalDate dataNascimento;
    private String email;
    private String telefone;
    // private String senha; // A senha deve ser criptografada e não está no DTO

    // 💡 RELACIONAMENTO: Um usuário pode ter muitas compras.
    // 'mappedBy' indica o nome do campo na Entidade Compra que mapeia este relacionamento.
    // CascadeType.ALL garante que, ao deletar o usuário, as compras dele sejam deletadas (Atenção ao uso!)
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private List<Compra> compras;
}