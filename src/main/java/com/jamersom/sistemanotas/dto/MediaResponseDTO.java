package com.jamersom.sistemanotas.dto;

import java.math.BigDecimal;

public class MediaResponseDTO {

    private Long alunoId;

    private String alunoNome;

    private Long disciplinaId;

    private String disciplinaNome;

    private Integer bimestre;

    private BigDecimal media;

    private String situacao;

    private Integer quantidadeNotas;

    public MediaResponseDTO() {
    }

    public MediaResponseDTO(
            Long alunoId,
            String alunoNome,
            Long disciplinaId,
            String disciplinaNome,
            Integer bimestre,
            BigDecimal media,
            String situacao,
            Integer quantidadeNotas
    ) {
        this.alunoId = alunoId;
        this.alunoNome = alunoNome;
        this.disciplinaId = disciplinaId;
        this.disciplinaNome = disciplinaNome;
        this.bimestre = bimestre;
        this.media = media;
        this.situacao = situacao;
        this.quantidadeNotas = quantidadeNotas;
    }

    public Long getAlunoId() {
        return alunoId;
    }

    public String getAlunoNome() {
        return alunoNome;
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

    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
    }

    public void setAlunoNome(String alunoNome) {
        this.alunoNome = alunoNome;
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