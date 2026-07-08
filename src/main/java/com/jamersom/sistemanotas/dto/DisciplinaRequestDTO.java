package com.jamersom.sistemanotas.dto;

import jakarta.validation.constraints.NotBlank;

public class DisciplinaRequestDTO {

    @NotBlank(message = "O nome da disciplina é obrigatório")
    private String nome;

    @NotBlank(message = "O status é obrigatório")
    private String status;

    public DisciplinaRequestDTO() {
    }

    public DisciplinaRequestDTO(String nome, String status) {
        this.nome = nome;
        this.status = status;
    }

    public String getNome() {
        return nome;
    }

    public String getStatus() {
        return status;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}