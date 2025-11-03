package com.padaria.api.infrastructure.repository;




import com.padaria.api.infrastructure.entitys.Compra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
// Usa Long para o ID da Compra
public interface CompraRepository extends JpaRepository<Compra, Long> {

    // 💡 IMPORTANTE: Usa Long para o ID do Usuário, garantindo consistência.
    // O JpaRepository mapeia isso para a coluna 'usuario_id' na entidade Compra.
    List<Compra> findByUsuarioId(Long usuarioId);
}