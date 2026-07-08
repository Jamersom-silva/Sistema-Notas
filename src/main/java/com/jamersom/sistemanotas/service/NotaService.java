package com.jamersom.sistemanotas.service;

import com.jamersom.sistemanotas.dto.NotaRequestDTO;
import com.jamersom.sistemanotas.dto.NotaResponseDTO;
import com.jamersom.sistemanotas.model.Aluno;
import com.jamersom.sistemanotas.model.Disciplina;
import com.jamersom.sistemanotas.model.Nota;
import com.jamersom.sistemanotas.repository.AlunoRepository;
import com.jamersom.sistemanotas.repository.DisciplinaRepository;
import com.jamersom.sistemanotas.repository.NotaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotaService {

    private final NotaRepository notaRepository;
    private final AlunoRepository alunoRepository;
    private final DisciplinaRepository disciplinaRepository;

    public NotaService(
            NotaRepository notaRepository,
            AlunoRepository alunoRepository,
            DisciplinaRepository disciplinaRepository
    ) {
        this.notaRepository = notaRepository;
        this.alunoRepository = alunoRepository;
        this.disciplinaRepository = disciplinaRepository;
    }

    public NotaResponseDTO cadastrar(NotaRequestDTO requestDTO) {

        Aluno aluno = alunoRepository.findById(requestDTO.getAlunoId())
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado."));

        Disciplina disciplina = disciplinaRepository.findById(requestDTO.getDisciplinaId())
                .orElseThrow(() -> new RuntimeException("Disciplina não encontrada."));

        Nota nota = new Nota();

        nota.setAluno(aluno);
        nota.setDisciplina(disciplina);
        nota.setBimestre(requestDTO.getBimestre());
        nota.setTipoAvaliacao(requestDTO.getTipoAvaliacao());
        nota.setValor(requestDTO.getValor());
        nota.setDataLancamento(LocalDateTime.now());

        Nota notaSalva = notaRepository.save(nota);

        return converterParaResponseDTO(notaSalva);
    }

    public List<NotaResponseDTO> listarTodos() {

        return notaRepository.findAll()
                .stream()
                .map(this::converterParaResponseDTO)
                .toList();
    }

    public NotaResponseDTO buscarPorId(Long id) {

        Nota nota = notaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nota não encontrada."));

        return converterParaResponseDTO(nota);
    }

    public List<NotaResponseDTO> listarPorAluno(Long alunoId) {

        if (!alunoRepository.existsById(alunoId)) {
            throw new RuntimeException("Aluno não encontrado.");
        }

        return notaRepository.findByAlunoId(alunoId)
                .stream()
                .map(this::converterParaResponseDTO)
                .toList();
    }

    public List<NotaResponseDTO> listarPorDisciplina(Long disciplinaId) {

        if (!disciplinaRepository.existsById(disciplinaId)) {
            throw new RuntimeException("Disciplina não encontrada.");
        }

        return notaRepository.findByDisciplinaId(disciplinaId)
                .stream()
                .map(this::converterParaResponseDTO)
                .toList();
    }

    public List<NotaResponseDTO> listarPorAlunoEDisciplina(
            Long alunoId,
            Long disciplinaId
    ) {
        if (!alunoRepository.existsById(alunoId)) {
            throw new RuntimeException("Aluno não encontrado.");
        }

        if (!disciplinaRepository.existsById(disciplinaId)) {
            throw new RuntimeException("Disciplina não encontrada.");
        }

        return notaRepository.findByAlunoIdAndDisciplinaId(alunoId, disciplinaId)
                .stream()
                .map(this::converterParaResponseDTO)
                .toList();
    }

    public NotaResponseDTO atualizar(Long id, NotaRequestDTO requestDTO) {

        Nota nota = notaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nota não encontrada."));

        Aluno aluno = alunoRepository.findById(requestDTO.getAlunoId())
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado."));

        Disciplina disciplina = disciplinaRepository.findById(requestDTO.getDisciplinaId())
                .orElseThrow(() -> new RuntimeException("Disciplina não encontrada."));

        nota.setAluno(aluno);
        nota.setDisciplina(disciplina);
        nota.setBimestre(requestDTO.getBimestre());
        nota.setTipoAvaliacao(requestDTO.getTipoAvaliacao());
        nota.setValor(requestDTO.getValor());

        Nota notaAtualizada = notaRepository.save(nota);

        return converterParaResponseDTO(notaAtualizada);
    }

    public void excluir(Long id) {

        if (!notaRepository.existsById(id)) {
            throw new RuntimeException("Nota não encontrada.");
        }

        notaRepository.deleteById(id);
    }

    private NotaResponseDTO converterParaResponseDTO(Nota nota) {

        return new NotaResponseDTO(
                nota.getId(),
                nota.getAluno().getId(),
                nota.getAluno().getNomeCompleto(),
                nota.getDisciplina().getId(),
                nota.getDisciplina().getNome(),
                nota.getBimestre(),
                nota.getTipoAvaliacao(),
                nota.getValor(),
                nota.getDataLancamento()
        );
    }
}