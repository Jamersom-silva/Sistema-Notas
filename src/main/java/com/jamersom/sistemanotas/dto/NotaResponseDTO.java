package com.jamersom.sistemanotas.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class NotaResponseDTO {

    private Long id;

    private Long alunoId;

    private String alunoNome;

    private Long disciplinaId;

    private String disciplinaNome;

    private Integer bimestre;

    private String tipoAvaliacao;

    private BigDecimal valor;

    private LocalDateTime dataLancamento;

    public NotaResponseDTO() {
    }

    public NotaResponseDTO(
            Long id,
            Long alunoId,
            String alunoNome,
            Long disciplinaId,
            String disciplinaNome,
            Integer bimestre,
            String tipoAvaliacao,
            BigDecimal valor,
            LocalDateTime dataLancamento
    ) {
        this.id = id;
        this.alunoId = alunoId;
        this.alunoNome = alunoNome;
        this.disciplinaId = disciplinaId;
        this.disciplinaNome = disciplinaNome;
        this.bimestre = bimestre;
        this.tipoAvaliacao = tipoAvaliacao;
        this.valor = valor;
        this.dataLancamento = dataLancamento;
    }

    public Long getId() {
        return id;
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

    public String getTipoAvaliacao() {
        return tipoAvaliacao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public LocalDateTime getDataLancamento() {
        return dataLancamento;
    }

    public void setId(Long id) {
        this.id = id;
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

    public void setTipoAvaliacao(String tipoAvaliacao) {
        this.tipoAvaliacao = tipoAvaliacao;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public void setDataLancamento(LocalDateTime dataLancamento) {
        this.dataLancamento = dataLancamento;
    }
}