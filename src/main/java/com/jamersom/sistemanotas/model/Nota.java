package com.jamersom.sistemanotas.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "notas")
public class Nota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer bimestre;

    @Column(nullable = false)
    private String tipoAvaliacao;

    @Column(nullable = false, precision = 4, scale = 2)
    private BigDecimal valor;

    @Column(nullable = false)
    private LocalDateTime dataLancamento;

    @ManyToOne
    @JoinColumn(name = "aluno_id", nullable = false)
    private Aluno aluno;

    @ManyToOne
    @JoinColumn(name = "disciplina_id", nullable = false)
    private Disciplina disciplina;

    public Nota() {
    }

    public Nota(
            Long id,
            Integer bimestre,
            String tipoAvaliacao,
            BigDecimal valor,
            LocalDateTime dataLancamento,
            Aluno aluno,
            Disciplina disciplina
    ) {
        this.id = id;
        this.bimestre = bimestre;
        this.tipoAvaliacao = tipoAvaliacao;
        this.valor = valor;
        this.dataLancamento = dataLancamento;
        this.aluno = aluno;
        this.disciplina = disciplina;
    }

    public Long getId() {
        return id;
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

    public Aluno getAluno() {
        return aluno;
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public void setId(Long id) {
        this.id = id;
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

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public void setDisciplina(Disciplina disciplina) {
        this.disciplina = disciplina;
    }
}