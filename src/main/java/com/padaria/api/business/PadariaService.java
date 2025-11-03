package com.padaria.api.business;



import com.padaria.api.dto.PadariaRequestDTO;
import com.padaria.api.exceptions.ResourceNotFoundException;
import com.padaria.api.infrastructure.entitys.Padaria;
import com.padaria.api.infrastructure.repository.PadariaRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class PadariaService { // Ou PadariaServiceImpl se usar Interface

    private final PadariaRepository padariaRepository;

    @Autowired
    public PadariaService(PadariaRepository padariaRepository) {
        this.padariaRepository = padariaRepository;
    }

    @Transactional
    public Padaria salvar(PadariaRequestDTO padariaRequestDTO) {
        Padaria padaria = new Padaria();
        BeanUtils.copyProperties(padariaRequestDTO, padaria);
        return padariaRepository.save(padaria);
    }

    @Transactional(readOnly = true)
    public List<Padaria> listarTodos() {
        return padariaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Padaria> buscarPorId(Long id) {
        return padariaRepository.findById(id);
    }

    @Transactional
    public Optional<Padaria> atualizar(Long id, PadariaRequestDTO padariaRequestDTO) {

        return padariaRepository.findById(id)
                .map(padariaExistente -> {
                    BeanUtils.copyProperties(padariaRequestDTO, padariaExistente, "id");
                    return padariaRepository.save(padariaExistente);
                });
    }

    @Transactional
    public void deletar(Long id) {
        if (!padariaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Produto de Padaria não encontrado com ID: " + id);
        }
        padariaRepository.deleteById(id);
    }
}