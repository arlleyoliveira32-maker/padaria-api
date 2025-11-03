package com.padaria.api.dto;



import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate; // Usando LocalDate para data de nascimento

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioRequestDTO {

    @NotBlank(message = "O nome é obrigatório")
    @Size(max = 100, message = "O nome não deve exceder 100 caracteres")
    private String nome;

    @NotBlank(message = "O CPF é obrigatório")
    // Padrão que pode variar (ex: "XXX.XXX.XXX-XX")
    @Pattern(regexp = "^\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}$|^\\d{11}$", message = "CPF inválido")
    private String cpf;

    @NotNull(message = "A data de nascimento é obrigatória")
    @Past(message = "A data de nascimento deve estar no passado")
    private LocalDate dataNascimento;

    @NotBlank(message = "O email é obrigatório")
    @Email(message = "Formato de email inválido")
    private String email;

    @NotBlank(message = "O telefone é obrigatório")
    @Size(max = 20, message = "O telefone não deve exceder 20 caracteres")
    private String telefone;

    // A senha é geralmente necessária apenas no momento da criação ou atualização de senha.
    // Se for um campo obrigatório para cadastro, descomente:
    // @NotBlank(message = "A senha é obrigatória")
    // @Size(min = 6, message = "A senha deve ter no mínimo 6 caracteres")
    // private String senha;
}
