package com.jamersom.sistemanotas.service;

import com.jamersom.sistemanotas.dto.AlunoRequestDTO;
import com.jamersom.sistemanotas.dto.AlunoResponseDTO;
import com.jamersom.sistemanotas.model.Aluno;
import com.jamersom.sistemanotas.model.Turma;
import com.jamersom.sistemanotas.repository.AlunoRepository;
import com.jamersom.sistemanotas.repository.TurmaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final TurmaRepository turmaRepository;

    public AlunoService(
            AlunoRepository alunoRepository,
            TurmaRepository turmaRepository
    ) {
        this.alunoRepository = alunoRepository;
        this.turmaRepository = turmaRepository;
    }

    public AlunoResponseDTO cadastrar(AlunoRequestDTO requestDTO) {

        if (alunoRepository.existsByMatricula(requestDTO.getMatricula())) {
            throw new RuntimeException("Já existe um aluno cadastrado com essa matrícula.");
        }

        Turma turma = turmaRepository.findById(requestDTO.getTurmaId())
                .orElseThrow(() -> new RuntimeException("Turma não encontrada."));

        Aluno aluno = new Aluno();

        aluno.setNomeCompleto(requestDTO.getNomeCompleto());
        aluno.setMatricula(requestDTO.getMatricula());
        aluno.setDataNascimento(requestDTO.getDataNascimento());
        aluno.setNomeResponsavel(requestDTO.getNomeResponsavel());
        aluno.setTelefoneResponsavel(requestDTO.getTelefoneResponsavel());
        aluno.setStatus(requestDTO.getStatus());
        aluno.setTurma(turma);

        Aluno alunoSalvo = alunoRepository.save(aluno);

        return converterParaResponseDTO(alunoSalvo);
    }

    public List<AlunoResponseDTO> listarTodos() {

        return alunoRepository.findAll()
                .stream()
                .map(this::converterParaResponseDTO)
                .toList();
    }

    public AlunoResponseDTO buscarPorId(Long id) {

        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado."));

        return converterParaResponseDTO(aluno);
    }

    public AlunoResponseDTO atualizar(Long id, AlunoRequestDTO requestDTO) {

        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado."));

        if (!aluno.getMatricula().equals(requestDTO.getMatricula())
                && alunoRepository.existsByMatricula(requestDTO.getMatricula())) {
            throw new RuntimeException("Já existe um aluno cadastrado com essa matrícula.");
        }

        Turma turma = turmaRepository.findById(requestDTO.getTurmaId())
                .orElseThrow(() -> new RuntimeException("Turma não encontrada."));

        aluno.setNomeCompleto(requestDTO.getNomeCompleto());
        aluno.setMatricula(requestDTO.getMatricula());
        aluno.setDataNascimento(requestDTO.getDataNascimento());
        aluno.setNomeResponsavel(requestDTO.getNomeResponsavel());
        aluno.setTelefoneResponsavel(requestDTO.getTelefoneResponsavel());
        aluno.setStatus(requestDTO.getStatus());
        aluno.setTurma(turma);

        Aluno alunoAtualizado = alunoRepository.save(aluno);

        return converterParaResponseDTO(alunoAtualizado);
    }

    public void excluir(Long id) {

        if (!alunoRepository.existsById(id)) {
            throw new RuntimeException("Aluno não encontrado.");
        }

        alunoRepository.deleteById(id);
    }

    private AlunoResponseDTO converterParaResponseDTO(Aluno aluno) {

        Long turmaId = null;
        String turmaNome = null;

        if (aluno.getTurma() != null) {
            turmaId = aluno.getTurma().getId();
            turmaNome = aluno.getTurma().getNome();
        }

        return new AlunoResponseDTO(
                aluno.getId(),
                aluno.getNomeCompleto(),
                aluno.getMatricula(),
                aluno.getDataNascimento(),
                aluno.getNomeResponsavel(),
                aluno.getTelefoneResponsavel(),
                aluno.getStatus(),
                turmaId,
                turmaNome
        );
    }
}