package com.jamersom.sistemanotas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TurmaRequestDTO {

    @NotBlank(message = "O nome da turma é obrigatório")
    private String nome;

    @NotBlank(message = "A série é obrigatória")
    private String serie;

    @NotBlank(message = "O turno é obrigatório")
    private String turno;

    @NotNull(message = "O ano letivo é obrigatório")
    private Integer anoLetivo;

    @NotBlank(message = "O status é obrigatório")
    private String status;

    public TurmaRequestDTO() {
    }

    public TurmaRequestDTO(
            String nome,
            String serie,
            String turno,
            Integer anoLetivo,
            String status
    ) {
        this.nome = nome;
        this.serie = serie;
        this.turno = turno;
        this.anoLetivo = anoLetivo;
        this.status = status;
    }

    public String getNome() {
        return nome;
    }

    public String getSerie() {
        return serie;
    }

    public String getTurno() {
        return turno;
    }

    public Integer getAnoLetivo() {
        return anoLetivo;
    }

    public String getStatus() {
        return status;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public void setAnoLetivo(Integer anoLetivo) {
        this.anoLetivo = anoLetivo;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}