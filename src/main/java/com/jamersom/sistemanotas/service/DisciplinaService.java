package com.jamersom.sistemanotas.service;

import com.jamersom.sistemanotas.dto.DisciplinaRequestDTO;
import com.jamersom.sistemanotas.dto.DisciplinaResponseDTO;
import com.jamersom.sistemanotas.model.Disciplina;
import com.jamersom.sistemanotas.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DisciplinaService {

    private final DisciplinaRepository disciplinaRepository;

    public DisciplinaService(DisciplinaRepository disciplinaRepository) {
        this.disciplinaRepository = disciplinaRepository;
    }

    public DisciplinaResponseDTO cadastrar(DisciplinaRequestDTO requestDTO) {

        if (disciplinaRepository.existsByNome(requestDTO.getNome())) {
            throw new RuntimeException("Já existe uma disciplina cadastrada com esse nome.");
        }

        Disciplina disciplina = new Disciplina();

        disciplina.setNome(requestDTO.getNome());
        disciplina.setStatus(requestDTO.getStatus());

        Disciplina disciplinaSalva = disciplinaRepository.save(disciplina);

        return converterParaResponseDTO(disciplinaSalva);
    }

    public List<DisciplinaResponseDTO> listarTodos() {

        return disciplinaRepository.findAll()
                .stream()
                .map(this::converterParaResponseDTO)
                .toList();
    }

    public DisciplinaResponseDTO buscarPorId(Long id) {

        Disciplina disciplina = disciplinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disciplina não encontrada."));

        return converterParaResponseDTO(disciplina);
    }

    public DisciplinaResponseDTO atualizar(Long id, DisciplinaRequestDTO requestDTO) {

        Disciplina disciplina = disciplinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disciplina não encontrada."));

        if (!disciplina.getNome().equals(requestDTO.getNome())
                && disciplinaRepository.existsByNome(requestDTO.getNome())) {
            throw new RuntimeException("Já existe uma disciplina cadastrada com esse nome.");
        }

        disciplina.setNome(requestDTO.getNome());
        disciplina.setStatus(requestDTO.getStatus());

        Disciplina disciplinaAtualizada = disciplinaRepository.save(disciplina);

        return converterParaResponseDTO(disciplinaAtualizada);
    }

    public void excluir(Long id) {

        if (!disciplinaRepository.existsById(id)) {
            throw new RuntimeException("Disciplina não encontrada.");
        }

        disciplinaRepository.deleteById(id);
    }

    private DisciplinaResponseDTO converterParaResponseDTO(Disciplina disciplina) {

        return new DisciplinaResponseDTO(
                disciplina.getId(),
                disciplina.getNome(),
                disciplina.getStatus()
        );
    }
}