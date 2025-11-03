package com.padaria.api.controller;



import com.padaria.api.business.PadariaService;
import com.padaria.api.dto.PadariaRequestDTO;
import com.padaria.api.dto.PadariaResponseDTO;
import com.padaria.api.infrastructure.entitys.Padaria; // 💡 CORREÇÃO 1: Importação da Entidade Padaria
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/produtos")
public class PadariaController {

    private final PadariaService padariaService;

    @Autowired
    public PadariaController(PadariaService padariaService) {
        this.padariaService = padariaService;
    }

    @PostMapping
    public ResponseEntity<PadariaResponseDTO> criarProduto(@RequestBody @Valid PadariaRequestDTO padariaRequestDTO) {
        Padaria padariaSalva = padariaService.salvar(padariaRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(new PadariaResponseDTO(padariaSalva));
    }

    @GetMapping
    public ResponseEntity<List<PadariaResponseDTO>> listarTodosProdutos() {
        List<PadariaResponseDTO> responseDTOs = padariaService.listarTodos().stream()
                .map(PadariaResponseDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PadariaResponseDTO> buscarProdutoPorId(@PathVariable Long id) {
        return padariaService.buscarPorId(id)
                .map(PadariaResponseDTO::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PadariaResponseDTO> atualizarProduto(
            @PathVariable Long id,
            @RequestBody @Valid PadariaRequestDTO padariaRequestDTO) {

        return padariaService.atualizar(id, padariaRequestDTO)
                .map(PadariaResponseDTO::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id) {
        padariaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
