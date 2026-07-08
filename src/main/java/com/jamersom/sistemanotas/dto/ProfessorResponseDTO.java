package com.jamersom.sistemanotas.dto;

public class ProfessorResponseDTO {

    private Long id;

    private String nomeCompleto;

    private String email;

    private String telefone;

    private String status;

    public ProfessorResponseDTO() {
    }

    public ProfessorResponseDTO(
            Long id,
            String nomeCompleto,
            String email,
            String telefone,
            String status
    ) {
        this.id = id;
        this.nomeCompleto = nomeCompleto;
        this.email = email;
        this.telefone = telefone;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}