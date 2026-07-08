package com.jamersom.sistemanotas.service;

import com.jamersom.sistemanotas.dto.BoletimDisciplinaDTO;
import com.jamersom.sistemanotas.dto.BoletimResponseDTO;
import com.jamersom.sistemanotas.model.Aluno;
import com.jamersom.sistemanotas.model.Disciplina;
import com.jamersom.sistemanotas.model.Nota;
import com.jamersom.sistemanotas.repository.AlunoRepository;
import com.jamersom.sistemanotas.repository.DisciplinaRepository;
import com.jamersom.sistemanotas.repository.NotaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Service
public class BoletimService {

    private final AlunoRepository alunoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final NotaRepository notaRepository;

    public BoletimService(
            AlunoRepository alunoRepository,
            DisciplinaRepository disciplinaRepository,
            NotaRepository notaRepository
    ) {
        this.alunoRepository = alunoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.notaRepository = notaRepository;
    }

    public BoletimResponseDTO gerarBoletimPorAlunoEBimestre(
            Long alunoId,
            Integer bimestre
    ) {
        if (bimestre < 1 || bimestre > 4) {
            throw new RuntimeException("O bimestre deve ser entre 1 e 4.");
        }

        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado."));

        List<Disciplina> disciplinas = disciplinaRepository.findAll();

        List<BoletimDisciplinaDTO> disciplinasDoBoletim = new ArrayList<>();

        for (Disciplina disciplina : disciplinas) {

            List<Nota> notas = notaRepository.findByAlunoIdAndDisciplinaIdAndBimestre(
                    aluno.getId(),
                    disciplina.getId(),
                    bimestre
            );

            if (!notas.isEmpty()) {
                BigDecimal media = calcularMedia(notas);
                String situacao = definirSituacao(media);

                BoletimDisciplinaDTO boletimDisciplinaDTO = new BoletimDisciplinaDTO(
                        disciplina.getId(),
                        disciplina.getNome(),
                        bimestre,
                        media,
                        situacao,
                        notas.size()
                );

                disciplinasDoBoletim.add(boletimDisciplinaDTO);
            }
        }

        Long turmaId = null;
        String turmaNome = null;

        if (aluno.getTurma() != null) {
            turmaId = aluno.getTurma().getId();
            turmaNome = aluno.getTurma().getNome();
        }

        return new BoletimResponseDTO(
                aluno.getId(),
                aluno.getNomeCompleto(),
                aluno.getMatricula(),
                turmaId,
                turmaNome,
                bimestre,
                disciplinasDoBoletim
        );
    }

    private BigDecimal calcularMedia(List<Nota> notas) {

        BigDecimal soma = notas.stream()
                .map(Nota::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return soma.divide(
                BigDecimal.valueOf(notas.size()),
                2,
                RoundingMode.HALF_UP
        );
    }

    private String definirSituacao(BigDecimal media) {

        if (media.compareTo(BigDecimal.valueOf(7.0)) >= 0) {
            return "APROVADO";
        }

        if (media.compareTo(BigDecimal.valueOf(5.0)) >= 0) {
            return "RECUPERACAO";
        }

        return "REPROVADO";
    }
}