package com.jamersom.sistemanotas.dto;

import java.time.LocalDate;

public class AlunoResponseDTO {

    private Long id;

    private String nomeCompleto;

    private String matricula;

    private LocalDate dataNascimento;

    private String nomeResponsavel;

    private String telefoneResponsavel;

    private String status;

    private Long turmaId;

    private String turmaNome;

    public AlunoResponseDTO() {
    }

    public AlunoResponseDTO(
            Long id,
            String nomeCompleto,
            String matricula,
            LocalDate dataNascimento,
            String nomeResponsavel,
            String telefoneResponsavel,
            String status,
            Long turmaId,
            String turmaNome
    ) {
        this.id = id;
        this.nomeCompleto = nomeCompleto;
        this.matricula = matricula;
        this.dataNascimento = dataNascimento;
        this.nomeResponsavel = nomeResponsavel;
        this.telefoneResponsavel = telefoneResponsavel;
        this.status = status;
        this.turmaId = turmaId;
        this.turmaNome = turmaNome;
    }

    public Long getId() {
        return id;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public String getMatricula() {
        return matricula;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getNomeResponsavel() {
        return nomeResponsavel;
    }

    public String getTelefoneResponsavel() {
        return telefoneResponsavel;
    }

    public String getStatus() {
        return status;
    }

    public Long getTurmaId() {
        return turmaId;
    }

    public String getTurmaNome() {
        return turmaNome;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public void setNomeResponsavel(String nomeResponsavel) {
        this.nomeResponsavel = nomeResponsavel;
    }

    public void setTelefoneResponsavel(String telefoneResponsavel) {
        this.telefoneResponsavel = telefoneResponsavel;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTurmaId(Long turmaId) {
        this.turmaId = turmaId;
    }

    public void setTurmaNome(String turmaNome) {
        this.turmaNome = turmaNome;
    }
}