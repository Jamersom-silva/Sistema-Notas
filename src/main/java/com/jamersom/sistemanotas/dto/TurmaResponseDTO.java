package com.jamersom.sistemanotas.dto;

public class TurmaResponseDTO {

    private Long id;

    private String nome;

    private String serie;

    private String turno;

    private Integer anoLetivo;

    private String status;

    public TurmaResponseDTO() {
    }

    public TurmaResponseDTO(
            Long id,
            String nome,
            String serie,
            String turno,
            Integer anoLetivo,
            String status
    ) {
        this.id = id;
        this.nome = nome;
        this.serie = serie;
        this.turno = turno;
        this.anoLetivo = anoLetivo;
        this.status = status;
    }

    public Long getId() {
        return id;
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

    public void setId(Long id) {
        this.id = id;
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