package com.jamersom.sistemanotas.controller;

import com.jamersom.sistemanotas.dto.ProfessorRequestDTO;
import com.jamersom.sistemanotas.dto.ProfessorResponseDTO;
import com.jamersom.sistemanotas.service.ProfessorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/professores")
public class ProfessorController {

    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    @PostMapping
    public ResponseEntity<ProfessorResponseDTO> cadastrar(
            @RequestBody @Valid ProfessorRequestDTO requestDTO
    ) {
        ProfessorResponseDTO professorCadastrado = professorService.cadastrar(requestDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(professorCadastrado);
    }

    @GetMapping
    public ResponseEntity<List<ProfessorResponseDTO>> listarTodos() {

        List<ProfessorResponseDTO> professores = professorService.listarTodos();

        return ResponseEntity.ok(professores);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfessorResponseDTO> buscarPorId(
            @PathVariable Long id
    ) {
        ProfessorResponseDTO professor = professorService.buscarPorId(id);

        return ResponseEntity.ok(professor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfessorResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid ProfessorRequestDTO requestDTO
    ) {
        ProfessorResponseDTO professorAtualizado = professorService.atualizar(id, requestDTO);

        return ResponseEntity.ok(professorAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id
    ) {
        professorService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}