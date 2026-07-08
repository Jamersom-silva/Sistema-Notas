package com.jamersom.sistemanotas.service;

import com.jamersom.sistemanotas.dto.ProfessorRequestDTO;
import com.jamersom.sistemanotas.dto.ProfessorResponseDTO;
import com.jamersom.sistemanotas.model.Professor;
import com.jamersom.sistemanotas.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfessorService {

    private final ProfessorRepository professorRepository;

    public ProfessorService(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    public ProfessorResponseDTO cadastrar(ProfessorRequestDTO requestDTO) {

        if (professorRepository.existsByEmail(requestDTO.getEmail())) {
            throw new RuntimeException("Já existe um professor cadastrado com esse email.");
        }

        Professor professor = new Professor();

        professor.setNomeCompleto(requestDTO.getNomeCompleto());
        professor.setEmail(requestDTO.getEmail());
        professor.setTelefone(requestDTO.getTelefone());
        professor.setStatus(requestDTO.getStatus());

        Professor professorSalvo = professorRepository.save(professor);

        return converterParaResponseDTO(professorSalvo);
    }

    public List<ProfessorResponseDTO> listarTodos() {

        return professorRepository.findAll()
                .stream()
                .map(this::converterParaResponseDTO)
                .toList();
    }

    public ProfessorResponseDTO buscarPorId(Long id) {

        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor não encontrado."));

        return converterParaResponseDTO(professor);
    }

    public ProfessorResponseDTO atualizar(Long id, ProfessorRequestDTO requestDTO) {

        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor não encontrado."));

        if (!professor.getEmail().equals(requestDTO.getEmail())
                && professorRepository.existsByEmail(requestDTO.getEmail())) {
            throw new RuntimeException("Já existe um professor cadastrado com esse email.");
        }

        professor.setNomeCompleto(requestDTO.getNomeCompleto());
        professor.setEmail(requestDTO.getEmail());
        professor.setTelefone(requestDTO.getTelefone());
        professor.setStatus(requestDTO.getStatus());

        Professor professorAtualizado = professorRepository.save(professor);

        return converterParaResponseDTO(professorAtualizado);
    }

    public void excluir(Long id) {

        if (!professorRepository.existsById(id)) {
            throw new RuntimeException("Professor não encontrado.");
        }

        professorRepository.deleteById(id);
    }

    private ProfessorResponseDTO converterParaResponseDTO(Professor professor) {

        return new ProfessorResponseDTO(
                professor.getId(),
                professor.getNomeCompleto(),
                professor.getEmail(),
                professor.getTelefone(),
                professor.getStatus()
        );
    }
}