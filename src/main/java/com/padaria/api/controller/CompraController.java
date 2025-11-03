package com.padaria.api.controller;



import com.padaria.api.business.CompraService;
import com.padaria.api.dto.CompraRequestDTO;
import com.padaria.api.dto.CompraResponseDTO;
import com.padaria.api.infrastructure.entitys.Compra;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/compras")
public class CompraController {
    private final CompraService compraService;

    @Autowired
    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    @PostMapping
    public ResponseEntity<CompraResponseDTO> realizarCompra(@RequestBody @Valid
                                                            CompraRequestDTO compraRequestDTO) {
        Compra compraRealizada = compraService.realizarCompra(
                compraRequestDTO.getUsuarioId(),
                compraRequestDTO.getProdutosIds()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(new
                CompraResponseDTO(compraRealizada));
    }

    @GetMapping
    public ResponseEntity<List<CompraResponseDTO>> listarTodasCompras() {
        List<CompraResponseDTO> responseDTOs =
                compraService.listarTodasCompras().stream()
                        .map(CompraResponseDTO::new)
                        .collect(Collectors.toList());
        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompraResponseDTO> buscarCompraPorId(@PathVariable Long id) {
        return compraService.buscarCompraPorId(id)
                .map(CompraResponseDTO::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{usuarioId}")
    // 💡 A Linha que Estava com Erro: Garante que o tipo Long e o nome usuarioId estão corretos.
    public ResponseEntity<List<CompraResponseDTO>>
    buscarComprasPorUsuario(@PathVariable Long usuarioId) {
        List<CompraResponseDTO> responseDTOs =
                compraService.buscarComprasPorUsuario(usuarioId).stream()
                        .map(CompraResponseDTO::new)
                        .collect(Collectors.toList());
        return ResponseEntity.ok(responseDTOs);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCompra(@PathVariable Long id) {
        compraService.deletarCompra(id);
        return ResponseEntity.noContent().build();
    }
}