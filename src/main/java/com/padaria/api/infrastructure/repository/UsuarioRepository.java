package com.padaria.api.infrastructure.repository;

// UsuarioRepository.java (Interface)


import com.padaria.api.infrastructure.entitys.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
// Mantido no tipo Integer, pois era o seu código original.
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Método para buscar um usuário pelo email (mantido)
    Optional<Usuario> findByEmail(String email);

    // O método findById(Integer id) já é herdado aqui.
}