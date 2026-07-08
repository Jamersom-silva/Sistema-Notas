package com.jamersom.sistemanotas.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class NotaRequestDTO {

    @NotNull(message = "O aluno é obrigatório")
    private Long alunoId;

    @NotNull(message = "A disciplina é obrigatória")
    private Long disciplinaId;

    @NotNull(message = "O bimestre é obrigatório")
    @Min(value = 1, message = "O bimestre deve ser entre 1 e 4")
    @Max(value = 4, message = "O bimestre deve ser entre 1 e 4")
    private Integer bimestre;

    @NotBlank(message = "O tipo de avaliação é obrigatório")
    private String tipoAvaliacao;

    @NotNull(message = "O valor da nota é obrigatório")
    @DecimalMin(value = "0.00", message = "A nota não pode ser menor que 0")
    @DecimalMax(value = "10.00", message = "A nota não pode ser maior que 10")
    private BigDecimal valor;

    public NotaRequestDTO() {
    }

    public NotaRequestDTO(
            Long alunoId,
            Long disciplinaId,
            Integer bimestre,
            String tipoAvaliacao,
            BigDecimal valor
    ) {
        this.alunoId = alunoId;
        this.disciplinaId = disciplinaId;
        this.bimestre = bimestre;
        this.tipoAvaliacao = tipoAvaliacao;
        this.valor = valor;
    }

    public Long getAlunoId() {
        return alunoId;
    }

    public Long getDisciplinaId() {
        return disciplinaId;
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

    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
    }

    public void setDisciplinaId(Long disciplinaId) {
        this.disciplinaId = disciplinaId;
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
}