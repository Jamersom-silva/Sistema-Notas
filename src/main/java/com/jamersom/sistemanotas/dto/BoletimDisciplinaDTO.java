package com.jamersom.sistemanotas.dto;

import java.math.BigDecimal;

public class BoletimDisciplinaDTO {

    private Long disciplinaId;

    private String disciplinaNome;

    private Integer bimestre;

    private BigDecimal media;

    private String situacao;

    private Integer quantidadeNotas;

    public BoletimDisciplinaDTO() {
    }

    public BoletimDisciplinaDTO(
            Long disciplinaId,
            String disciplinaNome,
            Integer bimestre,
            BigDecimal media,
            String situacao,
            Integer quantidadeNotas
    ) {
        this.disciplinaId = disciplinaId;
        this.disciplinaNome = disciplinaNome;
        this.bimestre = bimestre;
        this.media = media;
        this.situacao = situacao;
        this.quantidadeNotas = quantidadeNotas;
    }

    public Long getDisciplinaId() {
        return disciplinaId;
    }

    public String getDisciplinaNome() {
        return disciplinaNome;
    }

    public Integer getBimestre() {
        return bimestre;
    }

    public BigDecimal getMedia() {
        return media;
    }

    public String getSituacao() {
        return situacao;
    }

    public Integer getQuantidadeNotas() {
        return quantidadeNotas;
    }

    public void setDisciplinaId(Long disciplinaId) {
        this.disciplinaId = disciplinaId;
    }

    public void setDisciplinaNome(String disciplinaNome) {
        this.disciplinaNome = disciplinaNome;
    }

    public void setBimestre(Integer bimestre) {
        this.bimestre = bimestre;
    }

    public void setMedia(BigDecimal media) {
        this.media = media;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    public void setQuantidadeNotas(Integer quantidadeNotas) {
        this.quantidadeNotas = quantidadeNotas;
    }
}