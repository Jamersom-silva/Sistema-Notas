package com.jamersom.sistemanotas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class AlunoRequestDTO {

    @NotBlank(message = "O nome completo é obrigatório")
    private String nomeCompleto;

    @NotBlank(message = "A matrícula é obrigatória")
    private String matricula;

    @NotNull(message = "A data de nascimento é obrigatória")
    private LocalDate dataNascimento;

    @NotBlank(message = "O nome do responsável é obrigatório")
    private String nomeResponsavel;

    @NotBlank(message = "O telefone do responsável é obrigatório")
    private String telefoneResponsavel;

    @NotBlank(message = "O status é obrigatório")
    private String status;

    @NotNull(message = "A turma é obrigatória")
    private Long turmaId;

    public AlunoRequestDTO() {
    }

    public AlunoRequestDTO(
            String nomeCompleto,
            String matricula,
            LocalDate dataNascimento,
            String nomeResponsavel,
            String telefoneResponsavel,
            String status,
            Long turmaId
    ) {
        this.nomeCompleto = nomeCompleto;
        this.matricula = matricula;
        this.dataNascimento = dataNascimento;
        this.nomeResponsavel = nomeResponsavel;
        this.telefoneResponsavel = telefoneResponsavel;
        this.status = status;
        this.turmaId = turmaId;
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
}