package com.padaria.api.business;



import com.padaria.api.dto.CompraRequestDTO; // Necessário para receber os dados
import com.padaria.api.exceptions.BadRequestException;
import com.padaria.api.exceptions.ResourceNotFoundException;
import com.padaria.api.infrastructure.entitys.Compra;
import com.padaria.api.infrastructure.entitys.Padaria;
import com.padaria.api.infrastructure.entitys.Usuario;
import com.padaria.api.infrastructure.repository.CompraRepository;
import com.padaria.api.infrastructure.repository.PadariaRepository;
import com.padaria.api.infrastructure.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Service
public class CompraService {
    private final CompraRepository compraRepository;
    private final UsuarioRepository usuarioRepository;
    private final PadariaRepository padariaRepository;

    @Autowired
    public CompraService(CompraRepository compraRepository, UsuarioRepository
            usuarioRepository, PadariaRepository padariaRepository) {
        this.compraRepository = compraRepository;
        this.usuarioRepository = usuarioRepository;
        this.padariaRepository = padariaRepository;
    }

    @Transactional
    // 💡 MUDANÇA CRUCIAL: Assume que o DTO (e o Controller) agora usa Long para os IDs de usuário/produto
    public Compra realizarCompra(Long usuarioId, List<Long> produtosIds) {

        // 1. Busca Usuário (usa Long)
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com ID: " + usuarioId));

        // 2. Busca Produtos (usa Long)
        List<Padaria> produtos = produtosIds.stream()
                .map(id -> padariaRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado com ID: " + id + " na lista de compra.")))
                .collect(Collectors.toList());

        if (produtos.isEmpty()) {
            throw new BadRequestException("A lista de produtos para a compra não pode estar vazia.");
        }

        // 3. Cálculo do valor total usando BigDecimal (corrigido)
        BigDecimal valorTotal = produtos.stream()
                .map(Padaria::getPreco)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (valorTotal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("O valor total da compra deve ser positivo.");
        }

        // 4. Cria e Salva a Compra
        Compra novaCompra = new Compra();
        novaCompra.setUsuario(usuario);
        novaCompra.setProdutos(produtos);
        novaCompra.setDataCompra(LocalDateTime.now());
        novaCompra.setValorTotal(valorTotal);

        return compraRepository.save(novaCompra);
    }

    @Transactional(readOnly = true)
    public List<Compra> listarTodasCompras() {
        return compraRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Compra> buscarCompraPorId(Long id) {
        return compraRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Compra> buscarComprasPorUsuario(Long usuarioId) {
        // Verifica se o usuário existe (usa Long)
        if (!usuarioRepository.existsById(usuarioId)) {
            throw new ResourceNotFoundException("Usuário não encontrado com ID: " + usuarioId + " para listar compras.");
        }
        return compraRepository.findByUsuarioId(usuarioId);
    }

    @Transactional
    public void deletarCompra(Long id) {
        if (!compraRepository.existsById(id)) {
            throw new ResourceNotFoundException("Compra não encontrada para deletar com ID: " + id);
        }
        compraRepository.deleteById(id);
    }
}