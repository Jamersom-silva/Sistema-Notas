package com.jamersom.sistemanotas.dto;

import java.util.List;

public class BoletimResponseDTO {

    private Long alunoId;

    private String alunoNome;

    private String matricula;

    private Long turmaId;

    private String turmaNome;

    private Integer bimestre;

    private List<BoletimDisciplinaDTO> disciplinas;

    public BoletimResponseDTO() {
    }

    public BoletimResponseDTO(
            Long alunoId,
            String alunoNome,
            String matricula,
            Long turmaId,
            String turmaNome,
            Integer bimestre,
            List<BoletimDisciplinaDTO> disciplinas
    ) {
        this.alunoId = alunoId;
        this.alunoNome = alunoNome;
        this.matricula = matricula;
        this.turmaId = turmaId;
        this.turmaNome = turmaNome;
        this.bimestre = bimestre;
        this.disciplinas = disciplinas;
    }

    public Long getAlunoId() {
        return alunoId;
    }

    public String getAlunoNome() {
        return alunoNome;
    }

    public String getMatricula() {
        return matricula;
    }

    public Long getTurmaId() {
        return turmaId;
    }

    public String getTurmaNome() {
        return turmaNome;
    }

    public Integer getBimestre() {
        return bimestre;
    }

    public List<BoletimDisciplinaDTO> getDisciplinas() {
        return disciplinas;
    }

    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
    }

    public void setAlunoNome(String alunoNome) {
        this.alunoNome = alunoNome;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setTurmaId(Long turmaId) {
        this.turmaId = turmaId;
    }

    public void setTurmaNome(String turmaNome) {
        this.turmaNome = turmaNome;
    }

    public void setBimestre(Integer bimestre) {
        this.bimestre = bimestre;
    }

    public void setDisciplinas(List<BoletimDisciplinaDTO> disciplinas) {
        this.disciplinas = disciplinas;
    }
}