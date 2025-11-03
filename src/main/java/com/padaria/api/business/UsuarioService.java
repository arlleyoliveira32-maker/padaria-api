package com.padaria.api.business;




import com.padaria.api.dto.UsuarioRequestDTO; // 💡 Adicionado para o método atualizar
import com.padaria.api.exceptions.BadRequestException;
import com.padaria.api.exceptions.ResourceNotFoundException;
import com.padaria.api.infrastructure.entitys.Usuario;
import com.padaria.api.infrastructure.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    @Autowired
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public Usuario salvarUsuario(Usuario usuario) {
        if (usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
            throw new BadRequestException("Já existe um usuário cadastrado com o email: " +
                    usuario.getEmail());
        }
        return usuarioRepository.save(usuario);
    }

    @Transactional(readOnly = true)
    public List<Usuario> listarTodosUsuarios() {
        return usuarioRepository.findAll();
    }

    // 💡 CORREÇÃO 1: Usa Long para o ID, alinhado com o JpaRepository
    @Transactional(readOnly = true)
    public Optional<Usuario> buscarUsuarioPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Usuario> buscarUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    // 💡 CORREÇÃO 2: Usa Long para o ID
    @Transactional
    public void deletarUsuario(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuário não encontrado para deletar com ID: " + id);
        }
        usuarioRepository.deleteById(id);
    }

    @Transactional
    public void deletarUsuarioPorEmail(String email) {
        usuarioRepository.findByEmail(email)
                .ifPresentOrElse(
                        usuarioRepository::delete,
                        () -> { throw new ResourceNotFoundException("Usuário com email " + email + " não encontrado para deleção."); }
                );
    }

    // 💡 CORREÇÃO 3: Usa Long para o ID
    @Transactional
    public Optional<Usuario> atualizar(Long id, UsuarioRequestDTO usuarioRequestDTO) {

        return usuarioRepository.findById(id)
                .map(usuarioExistente -> {

                    // Validação de Email
                    if (!usuarioExistente.getEmail().equals(usuarioRequestDTO.getEmail())) {
                        if (usuarioRepository.findByEmail(usuarioRequestDTO.getEmail()).isPresent()) {
                            throw new BadRequestException("O novo email já está em uso por outro usuário: " +
                                    usuarioRequestDTO.getEmail());
                        }
                    }

                    // Mapeamento dos campos do DTO para a Entidade Existente
                    usuarioExistente.setNome(usuarioRequestDTO.getNome());
                    usuarioExistente.setCpf(usuarioRequestDTO.getCpf());
                    // ⚠️ AQUI: Você precisará garantir que setDataNascimento aceite o tipo correto
                    // (provavelmente LocalDate ou LocalDateTime)
                    usuarioExistente.setDataNascimento(usuarioRequestDTO.getDataNascimento());
                    usuarioExistente.setEmail(usuarioRequestDTO.getEmail());
                    usuarioExistente.setTelefone(usuarioRequestDTO.getTelefone());

                    return usuarioRepository.save(usuarioExistente);
                });
    }
}