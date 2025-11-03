package com.padaria.api.infrastructure.repository;


import com.padaria.api.infrastructure.entitys.Padaria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// Usa Long para o ID da Entidade Padaria
public interface PadariaRepository extends JpaRepository<Padaria, Long> {

    // Você pode adicionar métodos de busca específicos aqui, se necessário.
    // Exemplo: Optional<Padaria> findByNome(String nome);
}