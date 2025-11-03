package com.padaria.api.dto;



import com.padaria.api.infrastructure.entitys.Usuario;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class UsuarioResponseDTO {

    private Long id; // ID do tipo Long
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;
    private String email;
    private String telefone;

    // NUNCA retorne a senha em um DTO de resposta!

    // Construtor para mapear a Entidade -> DTO
    public UsuarioResponseDTO(Usuario usuario) {
        this.id = usuario.getId();
        this.nome = usuario.getNome();
        this.cpf = usuario.getCpf();
        this.dataNascimento = usuario.getDataNascimento();
        this.email = usuario.getEmail();
        this.telefone = usuario.getTelefone();
    }
}
